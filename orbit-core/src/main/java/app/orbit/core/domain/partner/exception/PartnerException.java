package app.orbit.core.domain.partner.exception;

import app.orbit.core.global.exception.ServerException;
import app.orbit.core.global.exception.ServerExceptionResultType;

/**
 * 파트너 관련 예외 클래스
 */
public class PartnerException extends ServerException {
    public PartnerException(ServerExceptionResultType type) {
        super(type);
    }
}