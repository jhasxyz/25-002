package app.orbit.api.user.domain.cart.api;

import app.orbit.api.user.domain.cart.payload.request.CartCreateRequestDto;
import app.orbit.api.user.domain.cart.payload.response.CartGetResponseDto;
import app.orbit.api.user.domain.cart.payload.response.CartPathGetResponseDto;
import app.orbit.core.global.api.ServerResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Cart", description = "장바구니 APIs")
@SecurityRequirement(name = "access-token")
public interface CartApi {

    /**
     * 장바구니를 생성한다.
     */
    @Operation(summary = "장바구니 생성", description = "")
    ResponseEntity<ServerResult<CartPathGetResponseDto>> createCart(
        CartCreateRequestDto cartDto
    );

    /**
     * 장바구니를 조회한다.
     */
    @Operation(summary = "장바구니 조회", description = "")
    ResponseEntity<ServerResult<CartGetResponseDto>> getCart(
        // ...
    );
}