package app.orbit.core.global.security.logout.payload.response;

import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;

public record UserLogoutResponseDto(
    Boolean isSuccess
) implements ServerResponsePayload, Serializable {

    public Boolean isSuccess() {
        return isSuccess;
    }

    public static UserLogoutResponseDto create(Boolean isSuccess) {
        return new UserLogoutResponseDto(isSuccess);
    }
}