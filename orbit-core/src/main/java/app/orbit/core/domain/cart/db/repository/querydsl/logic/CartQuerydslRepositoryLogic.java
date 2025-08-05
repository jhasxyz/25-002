package app.orbit.core.domain.cart.db.repository.querydsl.logic;

import app.orbit.core.domain.cart.db.entity.Cart;
import app.orbit.core.domain.cart.db.entity.QCart;
import app.orbit.core.domain.cart.db.entity.QCartProduct;
import app.orbit.core.domain.cart.db.repository.querydsl.CartQuerydslRepository;
import app.orbit.core.domain.user.db.entity.QUser;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

/**
 * 장바구니 쿼리 클래스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@SuppressWarnings(value = {"ALL"})
public class CartQuerydslRepositoryLogic implements CartQuerydslRepository {
    private final JPAQueryFactory queryFactory;
    private final QUser user = QUser.user;
    private final QCart cart = QCart.cart;
    private final QCartProduct cartProduct = QCartProduct.cartProduct;

    @Override
    @Transactional(readOnly = true)
    public Optional<Cart> getCartByCartId(Long cartId) {
        Cart queryResult = queryFactory.select(cart).from(cart)
                .leftJoin(cart.cartProducts, cartProduct)
                .where(cart.id.eq(cartId))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Cart> getCartByUserId(Long userId) {
        Cart queryResult = queryFactory.select(cart).from(cart)
                .leftJoin(cart.cartProducts, cartProduct)
                .where(user.id.eq(userId))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }

    @Override
    @Transactional
    public void deleteCartByUserId(Long userId) {
        Long queryResult = queryFactory.delete(cart)
                .where(cart.user.id.eq(userId))
                .execute();
    }
}