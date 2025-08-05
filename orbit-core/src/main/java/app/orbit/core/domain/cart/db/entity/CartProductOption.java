package app.orbit.core.domain.cart.db.entity;

import app.orbit.core.domain.product.db.entity.Option;
import app.orbit.core.global.db.rds.entity.AbstractEntity;
import app.orbit.core.global.db.rds.meta.DomainEntity;
import app.orbit.core.global.db.rds.model.Money;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 장바구니 상품 옵션 클래스
 */
@Getter
@Entity
@Table(
    name = "cart_product_option",
    indexes = {
        // @Index(name = "cart_product_option_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "cart_product_option_uk_1", columnNames = {"cart_product_id", "option_id"}),
        // @UniqueConstraint(name = "cart_product_option_uk_2", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CartProductOption extends AbstractEntity implements DomainEntity {

    /**
     * 장바구니 상품 옵션 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 장바구니 상품 옵션 선택 [Y/N]
     */
    @Column(nullable = false)
    private String choice;

    /**
     * 장바구니 상품 옵션 선택 가격 [Y = ?/N = 0]
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "choice_price", nullable = false)),
    })
    private Money choicePrice;

    /**
     * 장바구니 상품
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private CartProduct cartProduct;

    /**
     * 옵션
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private Option option;

    /**
     * 장바구니 상품 옵션을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public CartProductOption(CartProduct cartProduct, Option option, String choice, Money choicePrice) {
        this.cartProduct = cartProduct;
        this.option = option;
        this.choice = choice;
        this.choicePrice = choicePrice;
    }

    /**
     * 장바구니 상품 옵션을 생성한다.
     */
    public static CartProductOption create(Option option, String choice) {
        return CartProductOption.builder()
                .option(option)
                .choice(choice)
                .choicePrice(option.getPrice())
                .build();
    }

    /**
     * 장바구니 상품을 수정한다.
     */
    public void updateCartProduct(CartProduct cartProduct) {
        this.cartProduct = cartProduct;
    }
}