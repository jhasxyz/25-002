package app.orbit.core.domain.cart.db.repository.querydsl;

import app.orbit.core.domain.cart.db.entity.Cart;
import java.util.Optional;

/**
 * 장바구니 쿼리 인터페이스
 */
public interface CartQuerydslRepository {

    /**
     * 장바구니를 조회한다.
     */
    Optional<Cart> getCartByCartId(
        Long cartId
    );

    /**
     * 장바구니를 조회한다.
     */
    Optional<Cart> getCartByUserId(
        Long userId
    );

    /**
     * 장바구니를 삭제한다.
     */
    void deleteCartByUserId(
        Long userId
    );
}