package app.orbit.core.global.security.logout.service;

import app.orbit.core.global.security.logout.payload.response.UserLogoutResponseDto;

public interface UserLogoutService {

    /**
     * 회원을 로그아웃 처리한다.
     */
    UserLogoutResponseDto logoutBy(
        String token
    );
}