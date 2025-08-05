package app.orbit.core.domain.cart.service.logic;

import app.orbit.core.domain.cart.db.entity.Cart;
import app.orbit.core.domain.cart.service.CartService;
import app.orbit.core.domain.cart.db.repository.CartQuery;
import app.orbit.core.domain.user.db.entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 장바구니 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CartServiceLogic implements CartService {
    private final CartQuery cartQuery;

    @Override
    @Transactional
    public Cart createCart(User user, Cart cart) {
        // 기존의 장바구니를 삭제한다.
        cartQuery.queryDeleteCartByUserId(user.getId());
        // 새로운 장바구니를 저장한다.
        cart = cartQuery.querySave(cart);

        return cart;
    }
}