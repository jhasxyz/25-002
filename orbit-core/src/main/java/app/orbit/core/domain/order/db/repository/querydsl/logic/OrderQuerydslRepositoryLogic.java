package app.orbit.core.domain.order.db.repository.querydsl.logic;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.entity.QOrder;
import app.orbit.core.domain.order.db.entity.type.OrderStateType;
import app.orbit.core.domain.order.db.repository.OrderSearch;
import app.orbit.core.domain.order.db.repository.OrderStageSearchFilterType;
import app.orbit.core.domain.order.db.repository.querydsl.OrderQuerydslRepository;
import app.orbit.core.domain.user.db.entity.QUser;
import app.orbit.core.global.db.rds.JpaUtils;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * 주문 쿼리 클래스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@SuppressWarnings(value = {"ALL"})
public class OrderQuerydslRepositoryLogic implements OrderQuerydslRepository {
    private final JPAQueryFactory queryFactory;
    private final QUser user = QUser.user;
    private final QOrder order = QOrder.order;

    @Override
    @Transactional(readOnly = true)
    public Optional<Order> getOrderByOrderCode(String orderCode) {
        Order queryResult = queryFactory.select(order).from(order)
                .where(order.code.eq(orderCode))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Order> getOrderByUserIdAndOrderCode(Long userId, String orderCode) {
        Order queryResult = queryFactory.select(order).from(order)
                .where(order.user.id.eq(userId), order.code.eq(orderCode))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Order> getRecentOrderByUserId(Long userId) {
        Order queryResult = queryFactory.select(order).from(order)
                .where(order.user.id.eq(userId), order.stateType.in(OrderStateType.PAY_COMPLETED))
                .orderBy(order.id.desc())
                .fetchFirst();

        return Optional.ofNullable(queryResult);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> getOrdersByProductGroupId(Long productGroupId) {
        List<Order> queryResults = queryFactory.select(order).from(order)
                .where(order.productGroup.id.eq(productGroupId))
                .fetch();

        return queryResults;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> getOrdersByProductGroupId(Long productGroupId, OrderStateType orderStateType) {
        List<Order> queryResults = queryFactory.select(order).from(order)
                .where(order.productGroup.id.eq(productGroupId), order.stateType.eq(orderStateType))
                .fetch();

        return queryResults;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Order> getOrdersPageByOrderSearch(Long productGroupId, OrderSearch orderSearch, Pageable pageable) {
        List<Order> queryResults = queryFactory.select(order).from(order)
                .where(order.productGroup.id.eq(productGroupId), orderSearch.getOrderSearchFilterExpression(), orderSearch.getOrderStageSearchFilterExpression())
                .orderBy(order.id.desc())
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        JPAQuery<Long> queryResultsCount = queryFactory.select(order.count()).from(order)
                .where(order.productGroup.id.eq(productGroupId), orderSearch.getOrderSearchFilterExpression(), orderSearch.getOrderStageSearchFilterExpression());

        return JpaUtils.toPage(queryResults, pageable, queryResultsCount::fetchOne);
    }

    @Override
    @Transactional(readOnly = true)
    public Slice<Order> getOrdersPageSliceByUserId(Long userId, Pageable pageable) {
        List<Order> queryResults = queryFactory.select(order).from(order)
                .where(order.user.id.eq(userId), OrderStageSearchFilterType.ORDER_COMPLETED.getExpression())
                .orderBy(order.id.desc())
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize() + 1)
                .fetch();

        return JpaUtils.toSlice(queryResults, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Slice<Order> getRecentOrdersPageSliceByUserId(Long userId, Pageable pageable) {
        List<Order> queryResults = queryFactory.select(order).from(order)
                .where(order.user.id.eq(userId), order.productGroup.productProgram.period.stopDate.goe(LocalDate.now()), OrderStageSearchFilterType.ORDER_COMPLETED.getExpression())
                .orderBy(order.id.desc())
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize() + 1)
                .fetch();

        return JpaUtils.toSlice(queryResults, pageable);
    }
}