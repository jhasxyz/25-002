package app.orbit.core.global.api;

import app.orbit.core.global.api.type.GlobalServerResultType;
import app.orbit.core.global.dto.ServerPayload;
import org.springframework.http.HttpStatus;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import java.io.Serializable;

/**
 * 서버 결과
 */
public record ServerResult<T>(
    @NonNull String code,
    @NonNull String message,
    @NonNull HttpStatus status,
    @Nullable T payload
) implements ServerPayload, Serializable {

    public static <T> ServerResult<T> ok() {
        ServerResultType result = GlobalServerResultType.SUCCESS;

        return new ServerResult<>(result.getCode(), result.getMessage(), result.getStatus(), null);
    }

    public static <T> ServerResult<T> ok(T payload) {
        ServerResultType result = GlobalServerResultType.SUCCESS;

        return new ServerResult<>(result.getCode(), result.getMessage(), result.getStatus(), payload);
    }

    public static <T> ServerResult<T> create(final ServerResultType result) {
        return new ServerResult<>(result.getCode(), result.getMessage(), result.getStatus(), null);
    }

    public static <T> ServerResult<T> create(final ServerResultType result, final T payload) {
        return new ServerResult<>(result.getCode(), result.getMessage(), result.getStatus(), payload);
    }
}