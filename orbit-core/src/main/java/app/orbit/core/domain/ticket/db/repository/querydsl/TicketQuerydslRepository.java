package app.orbit.core.domain.ticket.db.repository.querydsl;

import app.orbit.core.domain.ticket.db.entity.Ticket;
import app.orbit.core.domain.ticket.db.repository.TicketSearch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

/**
 * 티켓 쿼리 인터페이스
 */
public interface TicketQuerydslRepository {

    /**
     * 티켓을 확인한다.
     */
    Boolean getTicketExistenceByProductGroupId(
        Long productGroupId
    );

    /**
     * 티켓 개수를 확인한다.
     */
    Integer getTicketCountByUserIdAndProductId(
        Long userId,
        Long productId
    );

    /**
     * 티켓을 조회한다.
     */
    Optional<Ticket> getTicketByTicketCode(
        String ticketCode
    );

    /**
     * 티켓을 조회한다.
     */
    Optional<Ticket> getTicketByUserIdAndTicketCode(
        Long userId,
        String ticketCode
    );

    /**
     * 티켓 목록을 조회한다.
     */
    List<Ticket> getTicketsByOrderCode(
        String orderCode
    );

    /**
     * 티켓 목록을 조회한다.
     */
    Page<Ticket> getTicketsPageByProductGroupId(
        Long productGroupId,
        TicketSearch ticketSearch,
        Pageable pageable
    );
}