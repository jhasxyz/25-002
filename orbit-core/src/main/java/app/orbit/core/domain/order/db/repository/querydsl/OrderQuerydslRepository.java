package app.orbit.core.domain.order.db.repository.querydsl;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.entity.type.OrderStateType;
import app.orbit.core.domain.order.db.repository.OrderSearch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import java.util.List;
import java.util.Optional;

/**
 * 주문 쿼리 인터페이스
 */
public interface OrderQuerydslRepository {

    /**
     * 주문을 조회한다.
     */
    Optional<Order> getOrderByOrderCode(
        String orderCode
    );

    /**
     * 주문을 조회한다.
     */
    Optional<Order> getOrderByUserIdAndOrderCode(
        Long userId,
        String orderCode
    );

    /**
     * 주문을 조회한다.
     */
    Optional<Order> getRecentOrderByUserId(
        Long userId
    );

    /**
     * 주문 목록을 조회한다.
     */
    List<Order> getOrdersByProductGroupId(
        Long productGroupId
    );

    /**
     * 주문 목록을 조회한다.
     */
    List<Order> getOrdersByProductGroupId(
        Long productGroupId,
        OrderStateType orderStateType
    );

    /**
     * 주문 목록을 조회한다.
     */
    Page<Order> getOrdersPageByOrderSearch(
        Long productGroupId,
        OrderSearch orderSearch,
        Pageable pageable
    );

    /**
     * 주문 목록을 조회한다.
     */
    Slice<Order> getOrdersPageSliceByUserId(
        Long userId,
        Pageable pageable
    );

    /**
     * 주문 목록을 조회한다.
     */
    Slice<Order> getRecentOrdersPageSliceByUserId(
        Long userId,
        Pageable pageable
    );
}