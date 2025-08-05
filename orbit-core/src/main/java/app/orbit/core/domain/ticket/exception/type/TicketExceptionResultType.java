package app.orbit.core.domain.ticket.exception.type;

import app.orbit.core.global.exception.ServerExceptionResultType;
import app.orbit.core.global.exception.meta.ServerExceptionDocsDescription;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 티켓 관련 예외 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum TicketExceptionResultType implements ServerExceptionResultType {

    @ServerExceptionDocsDescription(value = "")
    TICKET_NOT_CANCELABLE("", "티켓을 취소할 수 없습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    TICKET_NOT_USABLE("", "티켓이 사용할 수 없습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    TICKET_NOT_USE_CANCELABLE("", "티켓이 사용 취소할 수 없습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    TICKET_ALREADY_USED("", "이미 사용된 티켓입니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    TICKET_NOT_EXISTED("", "티켓을 찾을 수 없습니다.", 404);

    private final String code;
    private final String message;
    private final Integer status;

    @Override
    public String getDescription() throws NoSuchFieldException {
        return "";
    }
}