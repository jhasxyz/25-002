package app.orbit.core.domain.cart.db;

import app.orbit.core.domain.cart.db.entity.Cart;
import app.orbit.core.domain.cart.db.entity.CartProduct;
import app.orbit.core.domain.cart.exception.CartException;
import app.orbit.core.domain.cart.exception.type.CartExceptionResultType;
import app.orbit.core.domain.product.db.entity.Product;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.ticket.db.repository.TicketQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Objects;

/**
 * 장바구니 유효성 검증 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class CartValidator {
    private final TicketQuery ticketQuery;

    /**
     * 장바구니 생성을 검증한다.
     */
    public void validateCreateCart(Cart cart) {
        // 장바구니 상품 중 1번째 상품을 가져온다.
        Product product = cart.getCartProduct().getProduct();
        // 상품 그룹을 가져온다.
        ProductGroup productGroup = product.getProductGroup();

        // 상품 그룹 조건을 검증한다. [상품 그룹 상태]
        this.validateProductGroupIsNotDisplayed(productGroup);
        // 상품 그룹 조건을 검증한다. [상품 그룹 날짜]
        this.validateProductGroupIsOrderableDateNotPassed(productGroup);
        // 상품 조건을 검증한다. [상품 종류 제한]
        this.validateProductTypeIsNotExceeded(cart);
        // 상품 조건을 검증한다. [상품 재고 제한]
        this.validateProductQuantityIsNotExceeded(cart, product);
        // 상품 조건을 검증한다. [상품 수량 제한]
        this.validateProductQuantityLimitIsNotExceeded(cart, product);
        // 옵션 그룹 조건을 검증한다. [옵션 그룹 선택]
        this.validateOptionGroupChoices(cart, product);
        // 옵션 조건을 검증한다. [옵션 선택]
        this.validateOptionChoices(cart);
    }

    /**
     * 상품 그룹 조건을 검증한다.
     * - 전시 중 이외 상태인 경우 장바구니에 담을 수 없다.
     */
    public void validateProductGroupIsNotDisplayed(ProductGroup productGroup) {
        productGroup.validateIsNotDisplayed();
    }

    /**
     * 상품 그룹 조건을 검증한다.
     * - 주문 가능한 날짜가 지난 경우 장바구니에 담을 수 없다.
     */
    public void validateProductGroupIsOrderableDateNotPassed(ProductGroup productGroup) {
        productGroup.validateIsOrderableDateNotPassed();
    }

    /**
     * 상품 조건을 검증한다.
     * - 재고가 부족한 경우 장바구니에 담을 수 없다.
     */
    public void validateProductQuantityIsNotExceeded(Cart cart, Product product) {
        product.validateOrderQuantity(cart.getProductQuantitySum());
    }

    /**
     * 상품 조건을 검증한다.
     * - 기존의 주문을 포함하여 주문 가능한 수량을 초과한 경우 장바구니에 담을 수 없다.
     */
    public void validateProductQuantityLimitIsNotExceeded(Cart cart, Product product) {
        int ticketQuantity = ticketQuery.queryGetTicketCountByUserIdAndProductId(cart.getUser().getId(), product.getId());

        product.validateOrderQuantityLimit(ticketQuantity + cart.getProductQuantitySum());
    }

    /**
     * 상품 조건을 검증한다.
     * - 1개의 상품 종류만 장바구니에 담을 수 있다.
     */
    public void validateProductTypeIsNotExceeded(Cart cart) {
        // 중복을 제외한 장바구니 상품 ID 목록을 가져온다.
        List<Long> productIds = cart.getProductIds();

        if (productIds.size() != 1) {
            throw new CartException(CartExceptionResultType.CART_PRODUCT_NOT_VALID);
        }
    }

    /**
     * 옵션 그룹 조건을 검증한다.
     */
    public void validateOptionGroupChoices(Cart cart, Product product) {
        // 상품의 옵션 그룹 ID 목록을 가져온다. [해당 상품에 적용된 모든 옵션 그룹]
        List<Long> optionGroupIds = product.getOptionGroupIds();
        // 장바구니 상품 목록을 가져온다.
        List<CartProduct> cartProducts = cart.getCartProducts();

        // 각 장바구니 상품은 상품에 적용된 모든 옵션 그룹을 선택해야 한다.
        cartProducts.forEach(cartProduct -> {
            if (!Objects.equals(this.getOptionGroupIds(cartProduct), optionGroupIds)) {
                throw new CartException(CartExceptionResultType.CART_PRODUCT_OPTION_NOT_VALID);
            }
        });
    }

    /**
     * 옵션 조건을 검증한다.
     */
    public void validateOptionChoices(Cart cart) {
        // 장바구니 상품 목록을 가져온다.
        List<CartProduct> cartProducts = cart.getCartProducts();

        // 각 장바구니 상품은 상품에 적용된 모든 옵션에 유효한 값을 선택해야 한다.
        cartProducts.forEach(cartProduct -> {
            cartProduct.getCartProductOptions().forEach(cartProductOption -> {
                cartProductOption.getOption().validateName(cartProductOption.getChoice());
            });
        });
    }

    /**
     * 옵션 그룹 ID 목록을 가져온다.
     */
    private List<Long> getOptionGroupIds(CartProduct cartProduct) {
        return cartProduct.getOptions().stream().map(option -> option.getOptionGroup().getId()).sorted().toList();
    }
}