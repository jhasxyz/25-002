package app.orbit.core.global.security.jwt.service.handler;

import app.orbit.core.global.exception.ServerException;
import app.orbit.core.global.exception.type.GlobalServerExceptionResultType;
import app.orbit.core.global.security.jwt.payload.JwtAccessDto;
import app.orbit.core.global.security.jwt.payload.JwtAccessResetDto;
import app.orbit.core.global.security.jwt.payload.JwtAuthenticationDto;
import app.orbit.core.global.security.login.service.UserLoginDetailsService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;

@Slf4j
@Service
public class JwtAuthenticationProvider {
    private final Key key;
    private final UserLoginDetailsService userLoginDetailsService;

    public JwtAuthenticationProvider(
        @Value(value = "${app.jwt.key}") String secretKey,
        UserLoginDetailsService userLoginDetailsService
    ) {
        this.key = Keys.hmacShaKeyFor(secretKey.getBytes());
        this.userLoginDetailsService = userLoginDetailsService;
    }

    /**
     * 토큰을 생성한다.
     */
    public JwtAuthenticationDto create(Long userId, String userAuthority) {
        long current = (new Date()).getTime();

        return JwtAuthenticationDto.of(
                this.createAccessToken(userId, userAuthority, new Date(current + 1 * 60 * 60 * 1000L)), // 1시간
                this.createAccessResetToken(userId, userAuthority, new Date(current + 24 * 60 * 60 * 1000L))); // 24시간
    }

    /**
     * 액세스 토큰을 생성한다.
     */
    private JwtAccessDto createAccessToken(Long userId, String userAuthority, Date tokenExpiry) {
        String token = Jwts.builder()
                .claim("User-ID", userId)
                .claim("User-Authority", userAuthority)
                .subject("Access-Token")
                .signWith((SecretKey) key, Jwts.SIG.HS512)
                .expiration(tokenExpiry)
                .compact();

        return JwtAccessDto.of(token, tokenExpiry);
    }

    /**
     * 액세스 리셋 토큰을 생성한다.
     */
    private JwtAccessResetDto createAccessResetToken(Long userId, String userAuthority, Date tokenExpiry) {
        String token = Jwts.builder()
                .claim("User-ID", userId)
                .claim("User-Authority", userAuthority)
                .subject("Access-Reset-Token")
                .signWith((SecretKey) key, Jwts.SIG.HS512)
                .expiration(tokenExpiry)
                .compact();

        return JwtAccessResetDto.of(token, tokenExpiry);
    }

    /**
     * 액세스 토큰을 검증한다.
     */
    public Boolean validateAccessToken(String token) {
        try {
            Jwts.parser().verifyWith((SecretKey) key).build().parseSignedClaims(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }

    /**
     * 액세스 리셋 토큰을 검증한다.
     */
    public Boolean validateAccessResetToken(String token) {
        try {
            Jwts.parser().verifyWith((SecretKey) key).build().parseSignedClaims(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }

    /**
     * 토큰의 클레임 정보를 가져온다.
     * - 만료된 토큰의 클레임 정보를 가져올 수 있다.
     */
    public Claims getTokenClaims(String token) {
        try {
            return Jwts.parser().verifyWith((SecretKey) key).build().parseSignedClaims(token).getPayload();
        } catch (ExpiredJwtException e) {
            return e.getClaims();
        } catch (JwtException e) {
            throw new ServerException(GlobalServerExceptionResultType.TOKEN_NOT_VALID);
        }
    }

    /**
     * 토큰의 만료 시간을 가져온다.
     */
    public Date getTokenExpiry(String token) {
        return getTokenClaims(token).getExpiration();
    }

    /**
     * 토큰의 남은 만료 시간을 가져온다.
     */
    public Date getTokenExpiryLeft(String token) {
        return new Date(this.getTokenExpiry(token).getTime() - new Date().getTime());
    }

    /**
     * 토큰의 회원 ID를 가져온다.
     */
    public Long getUserId(String token) {
        return getTokenClaims(token).get("User-ID", Long.class);
    }

    /**
     * 토큰의 회원 인증 정보를 가져온다.
     */
    public Authentication getAuthentication(String token) {
        UserDetails userDetails = userLoginDetailsService.getUserBy(this.getUserId(token));

        return new UsernamePasswordAuthenticationToken(userDetails, "", userDetails.getAuthorities());
    }
}