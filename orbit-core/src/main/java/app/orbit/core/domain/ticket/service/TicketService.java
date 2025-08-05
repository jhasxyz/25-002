package app.orbit.core.domain.ticket.service;

import app.orbit.core.domain.ticket.db.entity.Ticket;
import java.util.List;

/**
 * 티켓 서비스 인터페이스
 */
public interface TicketService {

    /**
     * 티켓을 생성한다. [+ RedissonLock]
     */
    List<Ticket> createTicket(
        String orderCode
    );

    /**
     * 티켓을 생성 취소한다. [+ RedissonLock]
     */
    List<Ticket> createCancelTicket(
        String orderCode
    );

    /**
     * 티켓을 사용한다.
     */
    Ticket useTicket(
        String ticketCode
    );

    /**
     * 티켓을 사용 취소한다.
     */
    Ticket useCancelTicket(
        String ticketCode
    );
}