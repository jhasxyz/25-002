package app.orbit.core.domain.cart.db.repository;

import app.orbit.core.domain.cart.db.entity.Cart;
import app.orbit.core.domain.cart.db.repository.query.CartQueryRepository;
import app.orbit.core.domain.cart.exception.CartException;
import app.orbit.core.domain.cart.exception.type.CartExceptionResultType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * 장바구니 쿼리 핸들러 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class CartQuery {
    private final CartQueryRepository cartQueryRepository;

    /**
     * 장바구니를 저장한다.
     */
    @Transactional
    public Cart querySave(Cart cart) {
        return cartQueryRepository.save(cart);
    }

    /**
     * 장바구니를 조회한다.
     */
    @Transactional(readOnly = true)
    public Cart queryGetCartByCartId(Long cartId) {
        return cartQueryRepository.getCartByCartId(cartId).orElseThrow(() -> new CartException(CartExceptionResultType.CART_NOT_EXISTED));
    }

    /**
     * 장바구니를 조회한다.
     */
    @Transactional(readOnly = true)
    public Cart queryGetCartByUserId(Long userId) {
        return cartQueryRepository.getCartByUserId(userId).orElseThrow(() -> new CartException(CartExceptionResultType.CART_NOT_EXISTED));
    }

    /**
     * 장바구니를 삭제한다.
     */
    @Transactional
    public void queryDeleteCartByUserId(Long userId) {
        cartQueryRepository.getCartByUserId(userId).ifPresent(cartQueryRepository::delete);

        // Querydsl로 장바구니를 직접 삭제할 경우, JPA 엔티티 그래프로 연관 관계인 장바구니 상품을 참조할 수 없고 외래키 제약 조건을 만족시킬 수 없다.
        // cartQueryRepository.deleteCartByUserId(userId);
    }
}