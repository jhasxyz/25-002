package app.orbit.core.global.security;

import app.orbit.core.global.exception.ServerException;
import app.orbit.core.global.exception.type.GlobalServerExceptionResultType;
import app.orbit.core.global.security.login.service.UserLoginDetails;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import java.util.Collection;
import java.util.Date;
import java.util.stream.Collectors;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class SecurityUtils {

    /**
     * 인증 정보의 회원 ID 값을 가져온다.
     */
    public static Long getUserId() {
        Object authentication = SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if (authentication instanceof UserLoginDetails userLoginDetails) {
            return userLoginDetails.id();
        } else {
            throw new ServerException(GlobalServerExceptionResultType.SECURITY_CONTEXT_NOT_FOUND);
        }
    }

    /**
     * 인증 정보의 회원 권한 값을 가져온다.
     */
    public static String getUserAuthority(Collection<? extends GrantedAuthority> authorities) {
        return authorities.stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));
    }

    /**
     * 액세스 토큰을 가져온다.
     */
    public static String getAccessToken(HttpServletRequest request) {
        String token = request.getHeader(HttpHeaders.AUTHORIZATION);

        if (StringUtils.hasText(token)) {
            // return token;
            if (token.startsWith("Bearer ")) {
                return token.replace("Bearer ", "").trim();
            }
        }

        return "";
    }

    /**
     * 인증 쿠키를 생성한다.
     */
    public static ResponseCookie createCookie(String name, String value, Date expiry) {
        Date current = new Date();

        return ResponseCookie.from(name, value)
                .domain("localhost").path("/")
                .sameSite("None").secure(true).httpOnly(true)
                .maxAge(expiry.getTime() - current.getTime())
                .build();
    }

    /**
     * 액세스 토큰 쿠키를 생성한다.
     */
    public static ResponseCookie createAccessTokenCookie(String value, Date expiry) {
        Date current = new Date();

        return ResponseCookie.from("Access-Token", value)
                .domain("localhost").path("/")
                .sameSite("None").secure(true).httpOnly(true)
                .maxAge(expiry.getTime() - current.getTime())
                .build();
    }

    /**
     * 액세스 리셋 토큰 쿠키를 생성한다.
     */
    public static ResponseCookie createAccessResetTokenCookie(String value, Date expiry) {
        Date current = new Date();

        return ResponseCookie.from("Access-Reset-Token", value)
                .domain("localhost").path("/")
                .sameSite("None").secure(true).httpOnly(true)
                .maxAge(expiry.getTime() - current.getTime())
                .build();
    }

//    /**
//     * 인증 쿠키를 생성한다.
//     */
//    public static String createAuthenticationCookie(String name, String value, Date expiry) {
//        return String.format("%s = %s; Domain = localhost; Path = /; Expires = %s; Secure; HttpOnly;", name, value, expiry);
//    }
//
//    /**
//     * 액세스 토큰 쿠키를 생성한다.
//     */
//    public static String createAccessTokenCookie(String value, Date expiry) {
//        return String.format("%s = %s; Domain = localhost; Path = /; Expires = %s; Secure; HttpOnly;", "Access-Token", value, expiry);
//    }
//
//    /**
//     * 액세스 리셋 토큰 쿠키를 생성한다.
//     */
//    public static String createAccessResetTokenCookie(String value, Date expiry) {
//        return String.format("%s = %s; Domain = localhost; Path = /; Expires = %s; Secure; HttpOnly;", "Access-Reset-Token", value, expiry);
//    }
}