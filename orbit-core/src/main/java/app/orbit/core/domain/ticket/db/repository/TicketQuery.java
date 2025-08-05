package app.orbit.core.domain.ticket.db.repository;

import app.orbit.core.domain.ticket.db.entity.Ticket;
import app.orbit.core.domain.ticket.db.repository.query.TicketQueryRepository;
import app.orbit.core.domain.ticket.exception.TicketException;
import app.orbit.core.domain.ticket.exception.type.TicketExceptionResultType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * 티켓 쿼리 핸들러 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class TicketQuery {
    private final TicketQueryRepository ticketQueryRepository;

    /**
     * 티켓을 저장한다.
     */
    @Transactional
    public Ticket querySave(Ticket ticket) {
        return ticketQueryRepository.save(ticket);
    }

    /**
     * 티켓 목록을 저장한다.
     */
    @Transactional
    public List<Ticket> querySaveAll(List<Ticket> tickets) {
        return ticketQueryRepository.saveAll(tickets);
    }

    /**
     * 티켓을 확인한다.
     */
    @Transactional(readOnly = true)
    public Boolean queryGetTicketExistenceByProductGroupId(Long productGroupId) {
        return ticketQueryRepository.getTicketExistenceByProductGroupId(productGroupId);
    }
    
    /**
     * 티켓 개수를 확인한다.
     */
    @Transactional(readOnly = true)
    public Integer queryGetTicketCountByUserIdAndProductId(Long userId, Long productId) {
        return ticketQueryRepository.getTicketCountByUserIdAndProductId(userId, productId);
    }

    /**
     * 티켓을 조회한다.
     */
    @Transactional(readOnly = true)
    public Ticket queryGetTicketByTicketCode(String ticketCode) {
        return ticketQueryRepository.getTicketByTicketCode(ticketCode).orElseThrow(() -> new TicketException(TicketExceptionResultType.TICKET_NOT_EXISTED));
    }

    /**
     * 티켓을 조회한다.
     */
    @Transactional(readOnly = true)
    public Ticket queryGetTicketByUserIdAndTicketCode(Long userId, String ticketCode) {
        return ticketQueryRepository.getTicketByUserIdAndTicketCode(userId, ticketCode).orElseThrow(() -> new TicketException(TicketExceptionResultType.TICKET_NOT_EXISTED));
    }

    /**
     * 티켓 목록을 조회한다.
     */
    @Transactional(readOnly = true)
    public List<Ticket> queryGetTicketsByOrderCode(String orderCode) {
        return ticketQueryRepository.getTicketsByOrderCode(orderCode);
    }

    /**
     * 티켓 목록을 조회한다.
     */
    @Transactional(readOnly = true)
    public Page<Ticket> queryGetTicketsPageByProductGroupId(Long productGroupId, String ticketSearch, String ticketSearchFilter, Pageable pageable) {
        return ticketQueryRepository.getTicketsPageByProductGroupId(productGroupId, TicketSearch.create(ticketSearch, ticketSearchFilter), pageable);
    }
}