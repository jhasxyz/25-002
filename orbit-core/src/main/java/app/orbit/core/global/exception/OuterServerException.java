package app.orbit.core.global.exception;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PUBLIC)
public class OuterServerException extends RuntimeException {
    private final String code;
    private final String message;
    private final Integer status;
}