package app.orbit.core.domain.order.event.handler;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.event.OrderCancelEvent;
import app.orbit.core.domain.order.event.OrderCompleteEvent;
import app.orbit.core.domain.order.service.OrderPaymentService;
import app.orbit.core.domain.order.db.repository.OrderQuery;
import app.orbit.core.domain.promotion.service.CouponService;
import app.orbit.core.domain.ticket.service.TicketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

/**
 * 주문 관련 이벤트 핸들러 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OrderEventHandler {
    private final OrderQuery orderQuery;
    private final OrderPaymentService orderPaymentService;
    private final CouponService couponService;
    private final TicketService ticketService;

    /**
     * 주문 완료 이벤트(롤백)에 의한 주문 취소 [OrderCompleteFailureByOrderCompleteEventHandler]
     * - 기존 트랜잭션이 롤백된 후에 실행(AFTER_ROLLBACK)되므로 새로운 트랜잭션을 시작한다.
     */
    @Async
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @TransactionalEventListener(phase = TransactionPhase.AFTER_ROLLBACK, classes = {OrderCompleteEvent.class})
    public void handle(OrderCompleteEvent event) {
        log.info("[INFO] Order ID: {} 주문 완료 실패", event.getOrderId());

        // 주문을 조회한다.
        Order order = orderQuery.queryGetOrderByOrderCode(event.getOrderCode());

        // 해당 주문을 취소한다.
        order.updateByOrderFailed();

        // 해당 주문에 쿠폰이 적용된 경우 쿠폰을 사용 취소한다.
        if (order.hasCoupon()) {
            couponService.useCancelCoupon(order.getUser().getId(), order.getCoupon().getId());
        }

        // 해당 주문의 티켓을 발급 취소한다.
        ticketService.createCancelTicket(event.getOrderCode());

        // 해당 주문이 유료 결제인 경우 PG 결제를 취소한다.
        if (order.isPaymentRequired()) {
            orderPaymentService.payCancel(order, event.getOrderPaymentGatewayKey(), "서버 오류로 인한 환불");
        }
    }

    /**
     * 주문 취소 이벤트에 의한 주문 취소 [OrderCancelByOrderCancelEventHandler]
     * - 기존 트랜잭션이 커밋된 후에 실행(AFTER_COMMIT)되므로 새로운 트랜잭션을 시작한다.
     */
    @Async
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, classes = {OrderCancelEvent.class})
    public void handle(OrderCancelEvent event) {
        log.info("[INFO] Order ID: {} 주문 취소", event.getOrderId());

        // 주문을 조회한다.
        Order order = orderQuery.queryGetOrderByOrderCode(event.getOrderCode());

        // 해당 주문의 결제 여부를 확인한다.
        if (!order.isPaymentRequired()) {
            // PG 결제를 이용하지 않은 경우 PG 결제 대행사에 취소할 결제가 없다.
            return;
        }

        String orderCancelReason = "주문 취소";
        if (event.getOrderStateType().isCanceledByPartnerUser()) {
            orderCancelReason = "파트너 회원에 의한 주문 취소";
        } else if (event.getOrderStateType().isCanceledByUser()) {
            orderCancelReason = "회원에 의한 주문 취소";
        }

        orderPaymentService.payCancel(order, order.getPaymentGateway().getKey(), orderCancelReason);
    }
}