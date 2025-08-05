package app.orbit.api.user.domain.cart.payload.request;

import app.orbit.core.domain.cart.db.factory.payload.CartCreateDto;
import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;
import java.util.List;

/**
 * 장바구니 생성 요청
 * @param cartProducts 장바구니 상품 목록
 */
public record CartCreateRequestDto(
    List<CartProductDto> cartProducts
) implements ServerRequestPayload, Serializable {

    /**
     * 장바구니 생성을 생성한다.
     */
    public CartCreateDto toCartCreateDto() {
        return new CartCreateDto(
                cartProducts.stream().map(cartProduct -> new CartCreateDto.CartProductDto(cartProduct.productId, cartProduct.productQuantity, cartProduct.cartProductOptions.stream().map(cartProductOption -> new CartCreateDto.CartProductOptionDto(cartProductOption.optionId, cartProductOption.optionChoice)).toList())).toList()
        );
    }

    /**
     * 장바구니 상품
     * @param productId 상품 ID
     * @param productQuantity 상품 수량
     * @param cartProductOptions 장바구니 상품 옵션 목록
     */
    public record CartProductDto(
        Long productId,
        Integer productQuantity,
        List<CartProductOptionDto> cartProductOptions
    ) implements ServerRequestPayload, Serializable {
        // ...
    }

    /**
     * 장바구니 상품 옵션
     * @param optionId 옵션 ID
     * @param optionChoice 옵션 선택
     */
    public record CartProductOptionDto(
        Long optionId,
        String optionChoice
    ) implements ServerRequestPayload, Serializable {
        // ...
    }
}