package app.orbit.core.domain.cart.event.handler;

import app.orbit.core.domain.cart.db.repository.CartQuery;
import app.orbit.core.domain.order.event.OrderCompleteEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

/**
 * 장바구니 관련 이벤트 핸들러 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class CartEventHandler {
    private final CartQuery cartQuery;

    /**
     * 주문 완료 이벤트에 의한 장바구니 삭제 [CartDeleteByOrderCompleteEventHandler]
     * - 주문 완료 시점에 의존하지 않기 때문에 비동기 처리한다.
     * - 기존 트랜잭션이 커밋된 후에 실행(AFTER_COMMIT)되므로 새로운 트랜잭션을 시작한다.
     */
    @Async
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, classes = {OrderCompleteEvent.class})
    public void handle(OrderCompleteEvent event) {
        log.info("[INFO] Order ID: {} [주문 완료, 장바구니 삭제]", event.getOrderId());

        cartQuery.queryDeleteCartByUserId(event.getUserId());
    }
}