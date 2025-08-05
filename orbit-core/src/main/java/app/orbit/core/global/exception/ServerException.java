package app.orbit.core.global.exception;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PUBLIC)
public class ServerException extends RuntimeException {
    private final ServerExceptionResultType type;

    public String getCode() {
        return this.type.getCode();
    }

    public String getMessage() {
        return this.type.getMessage();
    }

    public String getDescription() throws NoSuchFieldException {
        return this.type.getDescription();
    }

    public Integer getStatus() {
        return this.type.getStatus();
    }
}