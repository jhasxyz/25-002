package app.orbit.core.domain.ticket.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 티켓 상태 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum TicketStateType {

    /**
     * 사용 완료
     * - 예매한 티켓을 사용한 경우
     */
    USED("USED", "사용 완료"),

    /**
     * 예매 완료
     * - 티켓을 예매한 경우
     * - 사용한 티켓을 사용 취소한 경우
     */
    ORDER_COMPLETED("ORDER_COMPLETED", "예매 완료"),

    /**
     * 예매 취소
     * - 예매한 티켓을 취소한 경우
     */
    ORDER_CANCELED("ORDER_CANCELED", "예매 취소");

    private final String code;
    private final String content;

    public Boolean isUsed() {
        return this == TicketStateType.USED;
    }

    public Boolean isOrderCompleted() {
        return this == TicketStateType.ORDER_COMPLETED;
    }

    public Boolean isOrderCanceled() {
        return this == TicketStateType.ORDER_CANCELED;
    }

    public Boolean is(TicketStateType type) {
        return this == type;
    }
}