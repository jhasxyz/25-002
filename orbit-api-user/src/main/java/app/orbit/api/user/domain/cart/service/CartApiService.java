package app.orbit.api.user.domain.cart.service;

import app.orbit.api.user.domain.cart.payload.request.CartCreateRequestDto;
import app.orbit.api.user.domain.cart.payload.response.CartGetResponseDto;
import app.orbit.api.user.domain.cart.payload.response.CartPathGetResponseDto;

public interface CartApiService {

    /**
     * 장바구니를 생성한다.
     */
    CartPathGetResponseDto createCart(
        CartCreateRequestDto cartDto
    );

    /**
     * 장바구니를 조회한다.
     */
    CartGetResponseDto getCart(
        // ...
    );
}