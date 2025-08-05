package app.orbit.core.domain.order.event;

import app.orbit.core.global.event.Event;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

/**
 * 주문 생성 이벤트 클래스
 */
@Getter
public class OrderCreateEvent extends Event {

    /**
     * 주문 ID
     */
    private final Long orderId;
    
    /**
     * 회원 ID
     */
    private final Long userId;

    /**
     * 쿠폰 ID
     */
    private final Long couponId;

    /**
     * 쿠폰 사용 여부
     */
    private final Boolean isCouponUsed;

    /**
     * 주문 생성 이벤트를 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public OrderCreateEvent(Long orderId, Long userId, Long couponId, Boolean isCouponUsed) {
        this.orderId = orderId;
        this.userId = userId;
        this.couponId = couponId;
        this.isCouponUsed = isCouponUsed;
    }

    /**
     * 주문 생성 이벤트를 생성한다.
     */
    public static OrderCreateEvent create(Long orderId, Long userId, Long couponId, Boolean isCouponUsed) {
        return OrderCreateEvent.builder()
                .orderId(orderId)
                .userId(userId)
                .couponId(couponId)
                .isCouponUsed(isCouponUsed)
                .build();
    }
}