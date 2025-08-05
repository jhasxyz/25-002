package app.orbit.core.domain.cart.db.factory.payload;

import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;
import java.util.List;

/**
 * 장바구니 생성 클래스
 * @param cartProducts 장바구니 상품 목록
 */
public record CartCreateDto(
    List<CartProductDto> cartProducts
) implements ServerPayload, Serializable {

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
    ) implements ServerPayload, Serializable {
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
    ) implements ServerPayload, Serializable {
        // ...
    }
}