package app.orbit.core.domain.user.exception;

import app.orbit.core.global.exception.ServerException;
import app.orbit.core.global.exception.ServerExceptionResultType;

/**
 * 회원 관련 예외 클래스
 */
public class UserException extends ServerException {
    public UserException(ServerExceptionResultType type) {
        super(type);
    }
}