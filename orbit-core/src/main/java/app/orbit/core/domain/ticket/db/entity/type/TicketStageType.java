package app.orbit.core.domain.ticket.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 티켓 단계 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum TicketStageType {

    /**
     * 확인 대기
     */
    PENDING_CHECKED("PENDING_CHECKED", "확인 대기"),

    /**
     * 사용 대기
     */
    PENDING_USED("PENDING_USED", "사용 대기"),

    /**
     * 사용 완료
     */
    USED("USED", "사용 완료"),

    /**
     * 예매 완료
     */
    ORDER_COMPLETED("ORDER_COMPLETED", "예매 완료"),

    /**
     * 예매 취소
     */
    ORDER_CANCELED("ORDER_CANCELED", "예매 취소"),

    /**
     * 기간 만료
     */
    EXPIRED("EXPIRED", "기간 만료");

    private final String code;
    private final String content;

    public Boolean isPendingChecked() {
        return this == PENDING_CHECKED;
    }

    public Boolean isPendingUsed() {
        return this == PENDING_USED;
    }

    public Boolean isUsed() {
        return this == USED;
    }

    public Boolean isOrderCompleted() {
        return this == ORDER_COMPLETED;
    }

    public Boolean isOrderCanceled() {
        return this == ORDER_CANCELED;
    }

    public Boolean isExpired() {
        return this == EXPIRED;
    }

    public Boolean is(TicketStageType type) {
        return this == type;
    }
}