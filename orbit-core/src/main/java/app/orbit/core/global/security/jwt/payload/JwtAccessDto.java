package app.orbit.core.global.security.jwt.payload;

import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;
import java.util.Date;

public record JwtAccessDto(
    String token,
    Date tokenExpiry
) implements ServerPayload, Serializable {

    public static JwtAccessDto of(String token, Date tokenExpiry) {
        return new JwtAccessDto(token, tokenExpiry);
    }
}