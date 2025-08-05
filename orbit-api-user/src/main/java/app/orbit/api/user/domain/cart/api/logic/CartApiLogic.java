package app.orbit.api.user.domain.cart.api.logic;

import app.orbit.api.user.domain.cart.api.CartApi;
import app.orbit.api.user.domain.cart.payload.request.CartCreateRequestDto;
import app.orbit.api.user.domain.cart.payload.response.CartGetResponseDto;
import app.orbit.api.user.domain.cart.payload.response.CartPathGetResponseDto;
import app.orbit.api.user.domain.cart.service.CartApiService;
import app.orbit.core.global.api.ServerResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = {"/api"})
public class CartApiLogic implements CartApi {
    private final CartApiService cartApiService;

    @Override
    @PostMapping(value = {"/carts"})
    public ResponseEntity<ServerResult<CartPathGetResponseDto>> createCart(
        @RequestBody(required = true) CartCreateRequestDto cartDto
    ) {
        ServerResult<CartPathGetResponseDto> result = ServerResult.ok(cartApiService.createCart(cartDto));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/carts"})
    public ResponseEntity<ServerResult<CartGetResponseDto>> getCart(
        // ...
    ) {
        ServerResult<CartGetResponseDto> result = ServerResult.ok(cartApiService.getCart());

        return new ResponseEntity<>(result, result.status());
    }
}