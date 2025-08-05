package app.orbit.core.domain.ticket.db.repository.query;

import app.orbit.core.domain.ticket.db.entity.Ticket;
import app.orbit.core.domain.ticket.db.repository.querydsl.TicketQuerydslRepository;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 티켓 쿼리 인터페이스
 */
public interface TicketQueryRepository extends JpaRepository<Ticket, Long>, TicketQuerydslRepository {
    // ...
}