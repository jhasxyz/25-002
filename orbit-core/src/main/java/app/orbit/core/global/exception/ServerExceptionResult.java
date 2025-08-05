package app.orbit.core.global.exception;

import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;

public record ServerExceptionResult(
    String code,
    String message,
    Integer status
) implements ServerPayload, Serializable {

    public static ServerExceptionResult create(String code, String message, Integer status) {
        return new ServerExceptionResult(code, message, status);
    }
}