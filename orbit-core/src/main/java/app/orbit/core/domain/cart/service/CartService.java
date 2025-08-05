package app.orbit.core.domain.cart.service;

import app.orbit.core.domain.cart.db.entity.Cart;
import app.orbit.core.domain.user.db.entity.User;

/**
 * 장바구니 서비스 인터페이스
 */
public interface CartService {

    /**
     * 장바구니를 생성한다. [+ RedissonLock]
     * - 각 회원은 장바구니를 1개만 사용할 수 있다.
     */
    Cart createCart(
        User user,
        Cart cart
    );
}