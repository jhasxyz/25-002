package app.orbit.core.domain.ticket.service.logic;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.repository.OrderQuery;
import app.orbit.core.domain.ticket.db.entity.Ticket;
import app.orbit.core.domain.ticket.db.factory.TicketFactory;
import app.orbit.core.domain.ticket.service.TicketService;
import app.orbit.core.domain.ticket.db.repository.TicketQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * 티켓 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TicketServiceLogic implements TicketService {
    private final OrderQuery orderQuery;
    private final TicketQuery ticketQuery;
    private final TicketFactory ticketFactory;

    @Override
    @Transactional
    public List<Ticket> createTicket(String orderCode) {
        // 주문을 조회한다.
        Order order = orderQuery.queryGetOrderByOrderCode(orderCode);
        // 티켓 목록을 생성한다.
        List<Ticket> tickets = ticketFactory.toTickets(order);

        return ticketQuery.querySaveAll(tickets);
    }

    @Override
    @Transactional
    public List<Ticket> createCancelTicket(String orderCode) {
        // 티켓 목록을 조회한다.
        List<Ticket> tickets = ticketQuery.queryGetTicketsByOrderCode(orderCode);
        // 티켓 목록을 생성 취소한다.
        tickets.forEach(ticket -> {
            ticket.getOrderProduct().getProduct().decreaseOrderQuantity(1);
            ticket.updateByTicketCanceled();
        });

        return tickets;
    }

    @Override
    @Transactional
    public Ticket useTicket(String ticketCode) {
        // 티켓을 조회한다.
        Ticket ticket = ticketQuery.queryGetTicketByTicketCode(ticketCode);
        // 티켓을 사용한다.
        ticket.updateByTicketUsed();
        
        return ticket;
    }

    @Override
    @Transactional
    public Ticket useCancelTicket(String ticketCode) {
        // 티켓을 조회한다.
        Ticket ticket = ticketQuery.queryGetTicketByTicketCode(ticketCode);
        // 티켓을 사용 취소한다.
        ticket.updateByTicketUseCanceled();

        return ticket;
    }
}