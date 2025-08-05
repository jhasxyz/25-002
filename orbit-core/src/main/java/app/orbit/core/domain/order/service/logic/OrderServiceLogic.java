package app.orbit.core.domain.order.service.logic;

import app.orbit.core.domain.cart.db.entity.Cart;
import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.OrderValidator;
import app.orbit.core.domain.order.db.factory.OrderFactory;
import app.orbit.core.domain.order.service.OrderService;
import app.orbit.core.domain.order.db.repository.OrderQuery;
import app.orbit.core.domain.promotion.db.entity.Coupon;
import app.orbit.core.domain.user.db.entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 주문 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceLogic implements OrderService {
    private final OrderFactory orderFactory;
    private final OrderQuery orderQuery;
    private final OrderValidator orderValidator;

    @Override
    @Transactional
    public Order createOrder(Cart cart) {
        Order order = orderFactory.toOrder(cart);

        return orderQuery.querySave(order);
    }

    @Override
    @Transactional
    public Order createOrder(Cart cart, Coupon coupon) {
        Order order = orderFactory.toOrder(cart, coupon);

        return orderQuery.querySave(order);
    }

    @Override
    @Transactional
    public Order cancelOrder(String orderCode) {
        Order order = orderQuery.queryGetOrderByOrderCode(orderCode);
        order.updateByOrderCanceled(orderValidator);

        return order;
    }

    @Override
    @Transactional
    public Order cancelOrder(User user, String orderCode) {
        Order order = orderQuery.queryGetOrderByOrderCode(orderCode);
        order.updateByOrderCanceled(user, orderValidator);

        return order;
    }
}