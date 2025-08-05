package app.orbit.core.domain.order.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 주문 상태 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum OrderStateType {

    /**
     * 주문 준비
     */
    READY("READY", "주문 준비"),

    /**
     * 주문 결제 완료
     */
    PAY_COMPLETED("PAID", "주문 결제 완료"),

    /**
     * 주문 취소
     * - 회원에 의한 주문 취소
     */
    CANCELED_BY_USER("CANCELED_BY_USER", "주문 취소"),

    /**
     * 주문 취소
     * - 파트너 회원에 의한 주문 취소
     */
    CANCELED_BY_PARTNER_USER("CANCELED_BY_PARTNER_USER", "주문 취소"),

    /**
     * 주문 실패
     * - PG 결제 실패
     */
    FAILED("FAILED", "주문 실패");

    private final String code;
    private final String content;

    public Boolean isReady() {
        return this == READY;
    }

    public Boolean isPayCompleted() {
        return this == PAY_COMPLETED;
    }

    public Boolean isCanceledByUser() {
        return this == CANCELED_BY_USER;
    }

    public Boolean isCanceledByPartnerUser() {
        return this == CANCELED_BY_PARTNER_USER;
    }

    public Boolean isFailed() {
        return this == FAILED;
    }

    public Boolean is(OrderStateType type) {
        return this == type;
    }

    /**
     * 주문을 완료할 수 있는지 확인한다.
     */
    public Boolean isOrderCompletable() {
        return this == OrderStateType.READY;
    }

    /**
     * 주문을 취소할 수 있는지 확인한다.
     */
    public Boolean isOrderCancelable() {
        return this == OrderStateType.PAY_COMPLETED;
    }

    /**
     * 주문이 완료되었는지 확인한다.
     */
    public Boolean isOrderCompleted() {
        return this == OrderStateType.PAY_COMPLETED || this == OrderStateType.CANCELED_BY_PARTNER_USER || this == OrderStateType.CANCELED_BY_USER;
    }

    /**
     * 주문이 종료되었는지 확인한다.
     */
    public Boolean isOrderClosed() {
        return this == OrderStateType.FAILED;
    }
}