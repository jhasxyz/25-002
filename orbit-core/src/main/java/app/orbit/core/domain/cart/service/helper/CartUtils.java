package app.orbit.core.domain.cart.service.helper;

import app.orbit.core.domain.cart.db.entity.CartProduct;
import app.orbit.core.domain.cart.exception.CartException;
import app.orbit.core.domain.cart.exception.type.CartExceptionResultType;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.util.CollectionUtils;
import java.util.Comparator;
import java.util.List;

/**
 * 장바구니 관련 유틸리티 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class CartUtils {

    /**
     * 장바구니 이름을 가져온다.
     */
    public static String getCartName(List<CartProduct> cartProducts) {
        if (CollectionUtils.isEmpty(cartProducts)) {
            throw new CartException(CartExceptionResultType.CART_PRODUCT_NOT_EXISTED);
        }

        if (cartProducts.size() == 1) {
            return cartProducts.getFirst().getName();
        }

        return String.format("%s 외 %d건", getCartProduct(cartProducts).getName(), cartProducts.size() - 1);
    }

    /**
     * 장바구니 상품을 가져온다.
     * - 장바구니 상품 목록에서 1번째 장바구니 상품을 가져온다.
     */
    public static CartProduct getCartProduct(List<CartProduct> cartProducts) {
        return cartProducts.stream().min(Comparator.comparing(cartProduct -> cartProduct.getProduct().getId())).orElseThrow(() -> new CartException(CartExceptionResultType.CART_PRODUCT_NOT_EXISTED));
    }
}