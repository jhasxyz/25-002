package app.orbit.api.user.partner.domain.user.service;

import app.orbit.api.user.partner.domain.user.payload.request.UserCreateRequestDto;
import app.orbit.api.user.partner.domain.user.payload.response.UserGetResponseDto;

public interface UserApiService {

    /**
     * 회원을 생성한다.
     */
    UserGetResponseDto createUser(
        UserCreateRequestDto userDto
    );

    /**
     * 회원을 조회한다.
     */
    UserGetResponseDto getUser(
            // ...
    );
}