package app.orbit.core.global.security.jwt.payload;

import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;
import java.util.Date;

public record JwtAccessResetDto(
    String token,
    Date tokenExpiry
) implements ServerPayload, Serializable {

    public static JwtAccessResetDto of(String token, Date tokenExpiry) {
        return new JwtAccessResetDto(token, tokenExpiry);
    }
}