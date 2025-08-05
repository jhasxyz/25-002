package app.orbit.core.global.infrastructure.payment.exception;

import app.orbit.core.global.exception.ServerException;
import app.orbit.core.global.exception.ServerExceptionResultType;

public class OuterPaymentException extends ServerException {
    public OuterPaymentException(ServerExceptionResultType type) {
        super(type);
    }
}