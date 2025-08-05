package app.orbit.core.domain.cart.db.repository.query;

import app.orbit.core.domain.cart.db.entity.Cart;
import app.orbit.core.domain.cart.db.repository.querydsl.CartQuerydslRepository;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 장바구니 쿼리 인터페이스
 */
public interface CartQueryRepository extends JpaRepository<Cart, Long>, CartQuerydslRepository {
    // ...
}