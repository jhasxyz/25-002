package app.orbit.core.domain.promotion.event.handler;

import app.orbit.core.domain.order.event.OrderCancelEvent;
import app.orbit.core.domain.order.event.OrderCreateEvent;
import app.orbit.core.domain.promotion.service.CouponService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

/**
 * 프로모션 관련 이벤트 핸들러 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class PromotionEventHandler {
    private final CouponService couponService;

    /**
     * 주문 생성 이벤트에 의한 쿠폰 사용 [CouponUseByOrderCreateEventHandler]
     * - 기존 트랜잭션 내에서 실행(BEFORE_COMMIT)되므로 기존 트랜잭션에 포함된다.
     */
    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT, classes = {OrderCreateEvent.class})
    public void handle(OrderCreateEvent event) {
        log.info("[INFO] Order ID: {} 주문 생성, 쿠폰 사용", event.getOrderId());

        // 쿠폰 사용 여부를 확인한다.
        if (event.getIsCouponUsed()) {
            couponService.useCoupon(event.getUserId(), event.getCouponId());
        }
    }

    /**
     * 주문 취소 이벤트에 의한 쿠폰 사용 취소 [CouponUseCancelByOrderCreateEventHandler]
     * - 기존 트랜잭션 내에서 실행(BEFORE_COMMIT)되므로 기존 트랜잭션에 포함된다.
     */
    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT, classes = {OrderCancelEvent.class})
    public void handle(OrderCancelEvent event) {
        log.info("[INFO] Order ID: {} 주문 생성, 쿠폰 사용 취소", event.getOrderId());

        // 쿠폰 사용 여부를 확인한다.
        if (event.getIsCouponUsed()) {
            couponService.useCancelCoupon(event.getUserId(), event.getCouponId());
        }
    }
}