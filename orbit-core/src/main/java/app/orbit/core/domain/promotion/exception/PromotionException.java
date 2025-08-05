package app.orbit.core.domain.promotion.exception;

import app.orbit.core.global.exception.ServerException;
import app.orbit.core.global.exception.ServerExceptionResultType;

/**
 * 프로모션 관련 예외 클래스
 */
public class PromotionException extends ServerException {
    public PromotionException(ServerExceptionResultType type) {
        super(type);
    }
}