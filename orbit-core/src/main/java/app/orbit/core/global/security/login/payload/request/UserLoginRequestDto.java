package app.orbit.core.global.security.login.payload.request;

import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;

public record UserLoginRequestDto(
    String userName,
    String userPassword
) implements ServerRequestPayload, Serializable {
    // ...
}