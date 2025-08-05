package app.orbit.core.domain.cart.db.entity;

import app.orbit.core.domain.cart.db.CartValidator;
import app.orbit.core.domain.cart.exception.CartException;
import app.orbit.core.domain.cart.exception.type.CartExceptionResultType;
import app.orbit.core.domain.cart.service.helper.CartUtils;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.global.db.rds.entity.AbstractEntity;
import app.orbit.core.global.db.rds.meta.DomainEntity;
import app.orbit.core.global.db.rds.model.Money;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * 장바구니 클래스
 */
@Getter
@Entity
@Table(
    name = "cart",
    indexes = {
        // @Index(name = "cart_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "cart_uk_1", columnNames = {"user_id"}),
        // @UniqueConstraint(name = "cart_uk_2", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Cart extends AbstractEntity implements DomainEntity {

    /**
     * 장바구니 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 장바구니 이름
     */
    @Column(nullable = false)
    private String name;

    /**
     * 회원
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    /**
     * 장바구니 상품 목록
     */
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "cart")
    private final List<CartProduct> cartProducts = new ArrayList<>();

    /**
     * 장바구니를 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public Cart(User user, String name) {
        this.user = user;
        this.name = name;
    }

    /**
     * 장바구니를 생성한다.
     */
    public static Cart create(User user, List<CartProduct> cartProducts, CartValidator cartValidator) {
        // 장바구니를 생성한다.
        Cart cart = Cart.builder()
                .user(user)
                .name(CartUtils.getCartName(cartProducts))
                .build();
        // 장바구니와 장바구니 상품 목록의 연관 관계를 지정한다.
        for (CartProduct cartProduct : cartProducts) {
            cart.addCartProduct(cartProduct);
        }
        // 장바구니 생성을 검증한다.
        cartValidator.validateCreateCart(cart);

        return cart;
    }

    /**
     * 상품 목록 가격 합계를 가져온다.
     */
    public Money getProductPriceSum() {
        return this.cartProducts.stream().map(CartProduct::getPriceSum).reduce(Money.ZERO, Money::plus);
    }

    /**
     * 상품 목록 수량 합계를 가져온다.
     */
    public Integer getProductQuantitySum() {
        return this.cartProducts.stream().map(CartProduct::getQuantity).reduce(0, Integer::sum);
    }

    /**
     * 장바구니 결제 필요 여부를 확인한다.
     * - 장바구니 상품 목록 가격 합계가 0원보다 클 경우, 결제가 필요하다.
     */
    public Boolean isPaymentRequired() {
        return this.cartProducts.stream().map(CartProduct::isPaymentRequired).reduce(Boolean.FALSE, (Boolean::logicalOr));
    }

    /**
     * 장바구니 상품을 가져온다.
     * - 장바구니 상품 목록에서 1번째 장바구니 상품을 가져온다.
     */
    public CartProduct getCartProduct() {
        return this.cartProducts.stream().min(Comparator.comparing(cartProduct -> cartProduct.getProduct().getId())).orElseThrow(() -> new CartException(CartExceptionResultType.CART_PRODUCT_NOT_EXISTED));
    }

    /**
     * 장바구니 상품 목록에서 상품 ID 목록을 가져온다.
     */
    public List<Long> getProductIds() {
        return this.cartProducts.stream().map(cartProduct -> cartProduct.getProduct().getId()).distinct().toList();
    }

    /**
     * 장바구니 상품을 추가한다.
     */
    public void addCartProduct(CartProduct cartProduct) {
        this.cartProducts.add(cartProduct);
        cartProduct.updateCart(this);
    }
}