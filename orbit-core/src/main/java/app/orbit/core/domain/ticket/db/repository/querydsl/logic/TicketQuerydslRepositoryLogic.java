package app.orbit.core.domain.ticket.db.repository.querydsl.logic;

import app.orbit.core.domain.order.db.entity.QOrder;
import app.orbit.core.domain.order.db.entity.QOrderProduct;
import app.orbit.core.domain.ticket.db.entity.QTicket;
import app.orbit.core.domain.ticket.db.entity.Ticket;
import app.orbit.core.domain.ticket.db.repository.TicketSearch;
import app.orbit.core.domain.ticket.db.repository.TicketStageSearchFilterType;
import app.orbit.core.domain.ticket.db.repository.querydsl.TicketQuerydslRepository;
import app.orbit.core.global.db.rds.JpaUtils;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

/**
 * 티켓 쿼리 클래스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@SuppressWarnings(value = {"ALL"})
public class TicketQuerydslRepositoryLogic implements TicketQuerydslRepository {
    private final JPAQueryFactory queryFactory;
    private final QTicket ticket = QTicket.ticket;
    private final QOrder order = QOrder.order;
    private final QOrderProduct orderProduct = QOrderProduct.orderProduct;

    @Override
    @Transactional(readOnly = true)
    public Boolean getTicketExistenceByProductGroupId(Long productGroupId) {
        Integer queryResult = queryFactory.selectOne().from(ticket)
                .join(ticket.order, order)
                .where(order.productGroup.id.eq(productGroupId))
                .fetchFirst();

        return queryResult != null;
    }

    @Override
    @Transactional(readOnly = true)
    public Integer getTicketCountByUserIdAndProductId(Long userId, Long productId) {
        Long queryResult = queryFactory.select(ticket.count()).from(ticket)
                .join(ticket.orderProduct, orderProduct)
                .where(ticket.order.user.id.eq(userId), orderProduct.product.id.eq(productId), TicketStageSearchFilterType.TICKET_ISSUED.getExpression())
                .fetchOne();

        return queryResult.intValue();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Ticket> getTicketByTicketCode(String ticketCode) {
        Ticket queryResult = queryFactory.select(ticket).from(ticket)
                .where(ticket.code.eq(ticketCode))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Ticket> getTicketByUserIdAndTicketCode(Long userId, String ticketCode) {
        Ticket queryResult = queryFactory.select(ticket).from(ticket)
                .where(ticket.order.user.id.eq(userId), ticket.code.eq(ticketCode))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Ticket> getTicketsByOrderCode(String orderCode) {
        List<Ticket> queryResults = queryFactory.select(ticket).from(ticket)
                .where(ticket.order.code.eq(orderCode))
                .fetch();

        return queryResults;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Ticket> getTicketsPageByProductGroupId(Long productGroupId, TicketSearch ticketSearch, Pageable pageable) {
        List<Ticket> queryResults = queryFactory.select(ticket).from(ticket)
                .where(ticket.order.productGroup.id.eq(productGroupId), ticketSearch.getTicketSearchFilterExpression(), TicketStageSearchFilterType.TICKET_ISSUE_CANCELED.getExpression())
                .orderBy(ticket.id.desc())
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        JPAQuery<Long> queryResultsCount = queryFactory.select(ticket.count()).from(ticket)
                .where(ticket.order.productGroup.id.eq(productGroupId), ticketSearch.getTicketSearchFilterExpression(), TicketStageSearchFilterType.TICKET_ISSUE_CANCELED.getExpression());

        return JpaUtils.toPage(queryResults, pageable, queryResultsCount::fetchOne);
    }
}