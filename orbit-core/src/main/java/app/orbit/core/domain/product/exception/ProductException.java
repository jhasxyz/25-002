package app.orbit.core.domain.product.exception;

import app.orbit.core.global.exception.ServerException;
import app.orbit.core.global.exception.ServerExceptionResultType;

/**
 * 상품 관련 예외 클래스
 */
public class ProductException extends ServerException {
    public ProductException(ServerExceptionResultType type) {
        super(type);
    }
}