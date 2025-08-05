package app.orbit.core.domain.cart.exception.type;

import app.orbit.core.global.exception.ServerExceptionResultType;
import app.orbit.core.global.exception.meta.ServerExceptionDocsDescription;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 장바구니 관련 예외 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum CartExceptionResultType implements ServerExceptionResultType {

    @ServerExceptionDocsDescription(value = "")
    CART_PRODUCT_NOT_VALID("", "장바구니 상품이 잘못되었습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    CART_PRODUCT_OPTION_NOT_VALID("", "장바구니 상품 옵션이 잘못되었습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    CART_NOT_EXISTED("", "장바구니를 찾을 수 없습니다.", 404),

    @ServerExceptionDocsDescription(value = "")
    CART_PRODUCT_NOT_EXISTED("", "장바구니 상품을 찾을 수 없습니다.", 404);

    private final String code;
    private final String message;
    private final Integer status;

    @Override
    public String getDescription() throws NoSuchFieldException {
        return "";
    }
}