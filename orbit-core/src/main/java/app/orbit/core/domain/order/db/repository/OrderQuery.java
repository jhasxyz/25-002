package app.orbit.core.domain.order.db.repository;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.entity.type.OrderStateType;
import app.orbit.core.domain.order.db.repository.query.OrderQueryRepository;
import app.orbit.core.domain.order.exception.OrderException;
import app.orbit.core.domain.order.exception.type.OrderExceptionResultType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * 주문 쿼리 핸들러 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OrderQuery {
    private final OrderQueryRepository orderQueryRepository;

    /**
     * 주문을 저장한다.
     */
    @Transactional
    public Order querySave(Order order) {
        return orderQueryRepository.save(order);
    }

    /**
     * 주문을 조회한다.
     */
    @Transactional(readOnly = true)
    public Order queryGetOrderByOrderCode(String orderCode) {
        return orderQueryRepository.getOrderByOrderCode(orderCode).orElseThrow(() -> new OrderException(OrderExceptionResultType.ORDER_NOT_EXISTED));
    }

    /**
     * 주문을 조회한다.
     */
    @Transactional(readOnly = true)
    public Order queryGetOrderByUserIdAndOrderCode(Long userId, String orderCode) {
        return orderQueryRepository.getOrderByUserIdAndOrderCode(userId, orderCode).orElseThrow(() -> new OrderException(OrderExceptionResultType.ORDER_NOT_EXISTED));
    }

    /**
     * 최근 주문을 조회한다.
     */
    @Transactional(readOnly = true)
    public Order queryGetRecentOrderByUserId(Long userId) {
        return orderQueryRepository.getRecentOrderByUserId(userId).orElseThrow(() -> new OrderException(OrderExceptionResultType.ORDER_NOT_EXISTED));
    }

    /**
     * 주문 목록을 조회한다.
     */
    @Transactional(readOnly = true)
    public List<Order> queryGetOrdersByProductGroupId(Long productGroupId) {
        return orderQueryRepository.getOrdersByProductGroupId(productGroupId);
    }

    /**
     * 주문 목록을 조회한다.
     */
    @Transactional(readOnly = true)
    public List<Order> queryGetOrdersByProductGroupId(Long productGroupId, OrderStateType orderStateType) {
        return orderQueryRepository.getOrdersByProductGroupId(productGroupId, orderStateType);
    }

    /**
     * 주문 목록을 조회한다.
     */
    @Transactional(readOnly = true)
    public Page<Order> queryGetOrdersPage(Long productGroupId, String orderSearch, String orderSearchFilter, String orderStageSearchFilter, Pageable pageable) {
        return orderQueryRepository.getOrdersPageByOrderSearch(productGroupId, OrderSearch.create(orderSearch, orderSearchFilter, orderStageSearchFilter), pageable);
    }

    /**
     * 주문 목록을 조회한다.
     * - 전시 기간이 지난 주문까지 조회한다.
     */
    @Transactional(readOnly = true)
    public Slice<Order> queryGetOrdersPageSliceByUserId(Long userId, Pageable pageable) {
        return orderQueryRepository.getOrdersPageSliceByUserId(userId, pageable);
    }

    /**
     * 최근 주문 목록을 조회한다.
     * - 전시 기간이 지나지 않은 주문 목록을 조회한다.
     */
    @Transactional(readOnly = true)
    public Slice<Order> queryGetRecentOrdersPageSliceByUserId(Long userId, Pageable pageable) {
        return orderQueryRepository.getRecentOrdersPageSliceByUserId(userId, pageable);
    }
}