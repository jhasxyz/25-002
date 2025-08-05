package app.orbit.core.global.security.jwt.service.logic;

import app.orbit.core.global.security.SecurityUtils;
import app.orbit.core.global.security.jwt.service.handler.JwtAuthenticationProvider;
import app.orbit.core.global.security.jwt.payload.JwtAuthenticationDto;
import app.orbit.core.global.security.jwt.payload.response.JwtReissueResponseDto;
import app.orbit.core.global.security.jwt.repository.JwtAuthenticationRepository;
import app.orbit.core.global.security.jwt.service.JwtService;
import app.orbit.core.global.security.login.service.UserLoginDetails;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class JwtServiceLogic implements JwtService {
    private final JwtAuthenticationProvider jwtAuthenticationProvider;
    private final JwtAuthenticationRepository jwtAuthenticationRepository;

    /**
     * 토큰을 재발급 처리한다.
     */
    @Override
    @Transactional
    public JwtReissueResponseDto reissueBy(String token) {
        UserLoginDetails userDetails = (UserLoginDetails) this.getUserAuthentication(token).getDetails();

        if (token == null) {
            return JwtReissueResponseDto.create(false);
        }

        if (!jwtAuthenticationProvider.validateAccessResetToken(token)) {
            return JwtReissueResponseDto.create(false);
        }

        if (!token.equals(jwtAuthenticationRepository.getAccessResetToken(userDetails.id()))) {
            // true(null:null), false(null:"token1", "token1":null, "token1":"token2")
            return JwtReissueResponseDto.create(false);
        }

        // 인증 토큰을 생성한다.
        JwtAuthenticationDto jwtDto = jwtAuthenticationProvider.create(userDetails.id(), SecurityUtils.getUserAuthority(userDetails.getAuthorities()));
        // 액세스 리셋 토큰을 캐싱한다. (화이트 리스트 토큰을 캐싱한다.)
        jwtAuthenticationRepository.setAccessResetToken(userDetails.id(), jwtDto.accessReset().token(), jwtDto.accessReset().tokenExpiry());

        return JwtReissueResponseDto.create(jwtDto, true);
    }

    /**
     * 회원 인증 정보를 가져온다.
     */
    private Authentication getUserAuthentication(String token) {
        return jwtAuthenticationProvider.getAuthentication(token);
    }
}