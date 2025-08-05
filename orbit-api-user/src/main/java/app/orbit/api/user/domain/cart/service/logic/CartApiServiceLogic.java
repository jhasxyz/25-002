package app.orbit.api.user.domain.cart.service.logic;

import app.orbit.api.user.domain.cart.payload.request.CartCreateRequestDto;
import app.orbit.api.user.domain.cart.payload.response.CartGetResponseDto;
import app.orbit.api.user.domain.cart.payload.response.CartPathGetResponseDto;
import app.orbit.api.user.domain.cart.service.CartApiService;
import app.orbit.core.domain.cart.db.entity.Cart;
import app.orbit.core.domain.cart.db.factory.CartFactory;
import app.orbit.core.domain.cart.service.CartService;
import app.orbit.core.domain.cart.db.repository.CartQuery;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.repository.UserQuery;
import app.orbit.core.global.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class CartApiServiceLogic implements CartApiService {
    private final UserQuery userQuery;
    private final CartService cartService;
    private final CartQuery cartQuery;
    private final CartFactory cartFactory;

    @Override
    @Transactional
    public CartPathGetResponseDto createCart(CartCreateRequestDto cartDto) {
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        Cart cart = cartService.createCart(user, cartFactory.toCart(user, cartDto.toCartCreateDto()));

        return CartPathGetResponseDto.create(cart);
    }

    @Override
    @Transactional(readOnly = true)
    public CartGetResponseDto getCart() {
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        Cart cart = cartQuery.queryGetCartByUserId(user.getId());

        return CartGetResponseDto.create(cart);
    }
}