package app.orbit.core.domain.order.db.factory;

import app.orbit.core.domain.cart.db.entity.Cart;
import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.OrderValidator;
import app.orbit.core.domain.promotion.db.entity.Coupon;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 주문 관련 팩토리 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OrderFactory {
    private final OrderValidator orderValidator;

    /**
     * 주문으로 변환한다.
     */
    public Order toOrder(Cart cart) {
        return Order.create(cart, cart.getCartProduct().getProduct(), orderValidator);
    }

    /**
     * 주문으로 변환한다.
     */
    public Order toOrder(Cart cart, Coupon coupon) {
        return Order.create(cart, cart.getCartProduct().getProduct(), coupon, orderValidator);
    }
}