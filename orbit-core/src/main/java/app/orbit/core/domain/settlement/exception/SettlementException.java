package app.orbit.core.domain.settlement.exception;

import app.orbit.core.global.exception.ServerException;
import app.orbit.core.global.exception.ServerExceptionResultType;

/**
 * 정산 관련 예외 클래스
 */
public class SettlementException extends ServerException {
    public SettlementException(ServerExceptionResultType type) {
        super(type);
    }
}