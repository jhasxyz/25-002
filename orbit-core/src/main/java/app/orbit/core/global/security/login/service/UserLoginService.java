package app.orbit.core.global.security.login.service;

import app.orbit.core.global.security.login.payload.request.UserLoginRequestDto;
import app.orbit.core.global.security.login.payload.response.UserLoginResponseDto;

public interface UserLoginService {

    /**
     * 회원을 로그인 처리한다.
     */
    UserLoginResponseDto loginBy(
        UserLoginRequestDto userDto
    );
}