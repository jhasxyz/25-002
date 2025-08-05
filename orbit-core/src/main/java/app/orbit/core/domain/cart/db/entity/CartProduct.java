package app.orbit.core.domain.cart.db.entity;

import app.orbit.core.domain.product.db.entity.Option;
import app.orbit.core.domain.product.db.entity.Product;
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
import java.util.List;

/**
 * 장바구니 상품 클래스
 */
@Getter
@Entity
@Table(
    name = "cart_product",
    indexes = {
        // @Index(name = "cart_product_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "cart_product_uk_1", columnNames = {"cart_id", "product_id"}),
        // @UniqueConstraint(name = "cart_product_uk_2", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CartProduct extends AbstractEntity implements DomainEntity {

    /**
     * 장바구니 상품 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 장바구니 상품 가격
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "price", nullable = false)),
    })
    private Money price;

    /**
     * 장바구니 상품 수량
     */
    @Column(nullable = false)
    private Integer quantity;

    /**
     * 장바구니
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private Cart cart;

    /**
     * 상품
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private Product product;

    /**
     * 장바구니 상품 옵션 목록
     */
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "cartProduct")
    private final List<CartProductOption> cartProductOptions = new ArrayList<>();

    /**
     * 장바구니 상품을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public CartProduct(Cart cart, Product product, Money price, Integer quantity) {
        this.cart = cart;
        this.product = product;
        this.price = price;
        this.quantity = quantity;
    }

    /**
     * 장바구니 상품을 생성한다.
     */
    public static CartProduct create(Product product, Integer quantity, List<CartProductOption> cartProductOptions) {
        // 장바구니 상품을 생성한다.
        CartProduct cartProduct = CartProduct.builder()
                .product(product)
                .quantity(quantity)
                .price(product.getPrice())
                .build();
        // 장바구니 상품과 장바구니 상품 옵션 목록의 연관 관계를 지정한다.
        for (CartProductOption cartProductOption : cartProductOptions) {
            cartProduct.addCartProductOption(cartProductOption);
        }

        return cartProduct;
    }

    /**
     * 장바구니 상품 이름을 가져온다.
     */
    public String getName() {
        return String.format("%s %d매", this.product.getName(), this.quantity);
    }

    /**
     * 장바구니 상품 가격 합계를 가져온다.
     * - 장바구니 상품 가격 합계 = (상품 가격 + 옵션 가격 합계) * 상품 수량
     */
    public Money getPriceSum() {
        return this.price.plus(this.getOptionPriceSum()).multiply(this.quantity);
    }

    /**
     * 장바구니 상품 결제 필요 여부를 확인한다.
     * - 장바구니 상품 가격 합계가 0원보다 클 경우, 결제가 필요하다.
     */
    public Boolean isPaymentRequired() {
        return Money.ZERO.isLessThan(this.getPriceSum());
    }

    /**
     * 옵션 목록을 가져온다.
     */
    public List<Option> getOptions() {
        return this.cartProductOptions.stream().map(CartProductOption::getOption).toList();
    }

    /**
     * 옵션 가격 합계를 가져온다.
     */
    public Money getOptionPriceSum() {
        return this.cartProductOptions.stream().map(CartProductOption::getChoicePrice).reduce(Money.ZERO, Money::plus);
    }

    /**
     * 장바구니를 수정한다.
     */
    public void updateCart(Cart cart) {
        this.cart = cart;
    }

    /**
     * 장바구니 상품 옵션을 추가한다.
     */
    public void addCartProductOption(CartProductOption cartProductOption) {
        this.cartProductOptions.add(cartProductOption);
        cartProductOption.updateCartProduct(this);
    }
}