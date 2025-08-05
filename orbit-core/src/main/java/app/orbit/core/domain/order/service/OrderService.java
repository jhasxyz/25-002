package app.orbit.core.domain.order.service;

import app.orbit.core.domain.cart.db.entity.Cart;
import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.promotion.db.entity.Coupon;
import app.orbit.core.domain.user.db.entity.User;

/**
 * 주문 서비스 인터페이스
 */
public interface OrderService {

    /**
     * 주문을 생성한다. [+ RedissonLock]
     * - 유료 주문
     */
    Order createOrder(
        Cart cart
    );

    /**
     * 주문을 생성한다. [+ RedissonLock]
     * - 유료 주문 + 쿠폰 사용
     */
    Order createOrder(
        Cart cart,
        Coupon coupon
    );

    /**
     * 주문을 취소한다. [+ RedissonLock]
     */
    Order cancelOrder(
        String orderCode
    );

    /**
     * 주문을 취소한다. [+ RedissonLock]
     */
    Order cancelOrder(
        User user,
        String orderCode
    );
}