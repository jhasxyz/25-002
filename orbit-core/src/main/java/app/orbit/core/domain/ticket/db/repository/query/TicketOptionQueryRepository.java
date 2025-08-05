package app.orbit.core.domain.ticket.db.repository.query;

import app.orbit.core.domain.ticket.db.entity.TicketOption;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 티켓 옵션 쿼리 인터페이스
 */
public interface TicketOptionQueryRepository extends JpaRepository<TicketOption, Long> {
    // ...
}