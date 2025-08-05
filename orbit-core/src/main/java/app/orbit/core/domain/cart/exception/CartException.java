package app.orbit.core.domain.cart.exception;

import app.orbit.core.global.exception.ServerException;
import app.orbit.core.global.exception.ServerExceptionResultType;

/**
 * 장바구니 관련 예외 클래스
 */
public class CartException extends ServerException {
    public CartException(ServerExceptionResultType type) {
        super(type);
    }
}