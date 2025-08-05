package app.orbit.core.domain.ticket.event.handler;

import app.orbit.core.domain.order.event.OrderCancelEvent;
import app.orbit.core.domain.order.event.OrderCompleteEvent;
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
 * 티켓 관련 이벤트 핸들러 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class TicketEventHandler {
    private final TicketService ticketService;

    /**
     * 주문 완료 이벤트에 의한 티켓 생성 [TicketIssueByOrderCompleteEventHandler]
     * - 기존 트랜잭션이 커밋된 후에 실행(AFTER_COMMIT)되므로 새로운 트랜잭션을 시작한다.
     */
    @Async
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, classes = {OrderCompleteEvent.class})
    public void handle(OrderCompleteEvent event) {
        log.info("[INFO] Order ID: {} [주문 완료, 티켓 생성]", event.getOrderId());

        ticketService.createTicket(event.getOrderCode());
    }

    /**
     * 주문 취소 이벤트에 의한 티켓 생성 취소 [TicketIssueCancelByOrderCancelEventHandler]
     * - 기존 트랜잭션 내에서 실행(BEFORE_COMMIT)되므로 기존 트랜잭션에 포함된다.
     */
    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT, classes = {OrderCancelEvent.class})
    public void handle(OrderCancelEvent event) {
        log.info("[INFO] Order ID: {} [주문 취소, 티켓 생성 취소]", event.getOrderId());

        ticketService.createCancelTicket(event.getOrderCode());
    }
}