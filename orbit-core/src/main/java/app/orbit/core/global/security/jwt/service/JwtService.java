package app.orbit.core.global.security.jwt.service;

import app.orbit.core.global.security.jwt.payload.response.JwtReissueResponseDto;

public interface JwtService {

    /**
     * 토큰을 재발급 처리한다.
     */
    JwtReissueResponseDto reissueBy(
        String token
    );
}