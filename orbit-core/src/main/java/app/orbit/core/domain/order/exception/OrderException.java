package app.orbit.core.domain.order.exception;

import app.orbit.core.global.exception.ServerException;
import app.orbit.core.global.exception.ServerExceptionResultType;

/**
 * 주문 관련 예외 클래스
 */
public class OrderException extends ServerException {
    public OrderException(ServerExceptionResultType type) {
        super(type);
    }
}