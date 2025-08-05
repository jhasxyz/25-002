package app.orbit.core.global.security.logout.service.logic;

import app.orbit.core.global.security.jwt.repository.JwtAuthenticationRepository;
import app.orbit.core.global.security.jwt.service.handler.JwtAuthenticationProvider;
import app.orbit.core.global.security.login.service.UserLoginDetails;
import app.orbit.core.global.security.logout.payload.response.UserLogoutResponseDto;
import app.orbit.core.global.security.logout.service.UserLogoutService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserLogoutServiceLogic implements UserLogoutService {
    private final JwtAuthenticationProvider jwtAuthenticationProvider;
    private final JwtAuthenticationRepository jwtAuthenticationRepository;

    @Override
    @Transactional
    public UserLogoutResponseDto logoutBy(String token) {
        UserLoginDetails userDetails = (UserLoginDetails) this.getUserAuthentication(token).getDetails();

        // 액세스 리셋 토큰을 삭제한다. (화이트 리스트 토큰을 삭제한다.)
        jwtAuthenticationRepository.unsetAccessResetToken(userDetails.id());
        // 액세스 토큰을 캐싱한다. (블랙 리스트 토큰을 캐싱한다.)
        jwtAuthenticationRepository.setAccessToken(userDetails.id(), token, jwtAuthenticationProvider.getTokenExpiryLeft(token));

        return UserLogoutResponseDto.create(true);
    }

    /**
     * 회원 인증 정보를 가져온다.
     */
    private Authentication getUserAuthentication(String token) {
        return jwtAuthenticationProvider.getAuthentication(token);
    }
}