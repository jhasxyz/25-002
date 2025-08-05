package app.orbit.core.domain.order.db.entity;

import app.orbit.core.domain.cart.db.entity.CartProductOption;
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
 * 주문 상품 옵션 클래스
 */
@Getter
@Entity
@Table(
    name = "order_product_option",
    indexes = {
        // @Index(name = "order_product_option_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "order_product_option_uk_1", columnNames = {"order_product_id", "option_id"}),
        // @UniqueConstraint(name = "order_product_option_uk_2", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OrderProductOption extends AbstractEntity implements DomainEntity {

    /**
     * 주문 상품 옵션 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 주문 상품 옵션 선택 [Y/N]
     */
    @Column(nullable = false)
    private String choice;

    /**
     * 주문 상품 옵션 선택 가격 [Y = ?/N = 0]
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "choice_price", nullable = false)),
    })
    private Money choicePrice;

    /**
     * 주문 상품
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private OrderProduct orderProduct;

    /**
     * 옵션
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private Option option;

    /**
     * 주문 상품 옵션을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public OrderProductOption(OrderProduct orderProduct, Option option, String choice, Money choicePrice) {
        this.orderProduct = orderProduct;
        this.option = option;
        this.choice = choice;
        this.choicePrice = choicePrice;
    }

    /**
     * 주문 상품 옵션을 생성한다.
     */
    public static OrderProductOption create(CartProductOption cartProductOption) {
        return OrderProductOption.builder()
                .option(cartProductOption.getOption())
                .choice(cartProductOption.getChoice())
                .choicePrice(cartProductOption.getChoicePrice())
                .build();
    }

    /**
     * 주문 상품을 수정한다.
     */
    public void updateOrderProduct(OrderProduct orderProduct) {
        this.orderProduct = orderProduct;
    }
}