package app.orbit.core.domain.order.service;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.user.db.entity.User;

/**
 * 주문 결제 서비스 인터페이스
 */
public interface OrderPaymentService {

    /**
     * 주문을 결제한다. [+ RedissonLock]
     * - 무료 주문
     */
    Order pay(
        User user,
        Order order
    );

    /**
     * 주문을 결제한다. [+ RedissonLock]
     * - 유료 주문
     */
    Order pay(
        User user,
        Order order,
        String paymentKey,
        Integer paymentAmount
    );

    /**
     * 주문을 결제 취소한다.
     */
    Order payCancel(
        Order order,
        String paymentKey,
        String reason
    );
}