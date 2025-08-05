package app.orbit.core.global.security.jwt.payload;

import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;

public record JwtAuthenticationDto(
    JwtAccessDto access,
    JwtAccessResetDto accessReset
) implements ServerPayload, Serializable {

    public static JwtAuthenticationDto of(JwtAccessDto accessDto, JwtAccessResetDto accessResetDto) {
        return new JwtAuthenticationDto(accessDto, accessResetDto);
    }
}