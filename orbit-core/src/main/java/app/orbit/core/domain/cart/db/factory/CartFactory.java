package app.orbit.core.domain.cart.db.factory;

import app.orbit.core.domain.cart.db.CartValidator;
import app.orbit.core.domain.cart.db.entity.Cart;
import app.orbit.core.domain.cart.db.entity.CartProduct;
import app.orbit.core.domain.cart.db.entity.CartProductOption;
import app.orbit.core.domain.cart.db.factory.payload.CartCreateDto;
import app.orbit.core.domain.product.db.repository.OptionQuery;
import app.orbit.core.domain.product.db.repository.ProductQuery;
import app.orbit.core.domain.user.db.entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.util.List;

/**
 * 장바구니 관련 팩토리 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class CartFactory {
    private final OptionQuery optionQuery;
    private final ProductQuery productQuery;
    private final CartValidator cartValidator;

    /**
     * 장바구니로 변환한다.
     */
    public Cart toCart(User user, CartCreateDto cartDto) {
        List<CartCreateDto.CartProductDto> cartProductDtos = cartDto.cartProducts();

        List<CartProduct> cartProducts = cartProductDtos.stream()
                .map(cartProductDto -> CartProduct.create(
                        productQuery.queryGetProductByProductId(cartProductDto.productId()),
                        cartProductDto.productQuantity(),
                        cartProductDto.cartProductOptions().stream().map(cartProductOptionDto -> CartProductOption.create(optionQuery.queryGetOptionByOptionId(cartProductOptionDto.optionId()), cartProductOptionDto.optionChoice())).toList()))
                .toList();

        return Cart.create(user, cartProducts, cartValidator);
    }
}