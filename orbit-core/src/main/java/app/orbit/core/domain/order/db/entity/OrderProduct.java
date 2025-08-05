package app.orbit.core.domain.order.db.entity;

import app.orbit.core.domain.cart.db.entity.CartProduct;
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
 * 주문 상품 클래스
 */
@Getter
@Entity
@Table(
    name = "order_product",
    indexes = {
        // @Index(name = "order_product_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "order_product_uk_1", columnNames = {"order_id", "product_id"}),
        // @UniqueConstraint(name = "order_product_uk_2", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OrderProduct extends AbstractEntity implements DomainEntity {

    /**
     * 주문 상품 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 주문 상품 가격
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "price", nullable = false)),
    })
    private Money price;

    /**
     * 주문 상품 수량
     */
    @Column(nullable = false)
    private Integer quantity;

    /**
     * 주문
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private Order order;

    /**
     * 상품
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private Product product;

    /**
     * 주문 상품 옵션 목록
     */
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "orderProduct")
    private final List<OrderProductOption> orderProductOptions = new ArrayList<>();

    /**
     * 주문 상품을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public OrderProduct(Order order, Product product, Money price, Integer quantity) {
        this.order = order;
        this.product = product;
        this.price = price;
        this.quantity = quantity;
    }

    /**
     * 주문 상품을 생성한다.
     */
    public static OrderProduct create(CartProduct cartProduct) {
        // 주문 상품을 생성한다.
        OrderProduct orderProduct = OrderProduct.builder()
                .product(cartProduct.getProduct())
                .price(cartProduct.getProduct().getPrice())
                .quantity(cartProduct.getQuantity())
                .build();
        // 주문 상품 옵션 목록을 생성한다.
        List<OrderProductOption> orderProductOptions = cartProduct.getCartProductOptions().stream().map(OrderProductOption::create).toList();
        // 주문 상품과 주문 상품 옵션 목록의 연관 관계를 지정한다.
        for (OrderProductOption orderProductOption : orderProductOptions) {
            orderProduct.addOrderProductOption(orderProductOption);
        }

        return orderProduct;
    }

    /**
     * 주문 상품 이름을 가져온다.
     */
    public String getName() {
        return String.format("%s %d매", this.product.getName(), this.quantity);
    }

    /**
     * 주문 상품 가격 합계를 가져온다.
     * - 주문 상품 가격 합계 = (상품 가격 + 옵션 가격 합계) * 상품 수량
     */
    public Money getPriceSum() {
        return this.price.plus(this.getOptionPriceSum()).multiply(this.quantity);
    }

    /**
     * 주문 상품 결제 필요 여부를 확인한다.
     * - 주문 상품 가격 합계가 0원보다 클 경우, 결제가 필요하다.
     */
    public Boolean isPaymentRequired() {
        return Money.ZERO.isLessThan(this.getPriceSum());
    }

    /**
     * 옵션 목록을 가져온다.
     */
    public List<Option> getOptions() {
        return this.orderProductOptions.stream().map(OrderProductOption::getOption).toList();
    }

    /**
     * 옵션 가격 합계를 가져온다.
     */
    public Money getOptionPriceSum() {
        return this.orderProductOptions.stream().map(OrderProductOption::getChoicePrice).reduce(Money.ZERO, Money::plus);
    }

    /**
     * 주문을 수정한다.
     */
    public void updateOrder(Order order) {
        this.order = order;
    }

    /**
     * 주문 상품 옵션을 추가한다.
     */
    public void addOrderProductOption(OrderProductOption orderProductOption) {
        this.orderProductOptions.add(orderProductOption);
        orderProductOption.updateOrderProduct(this);
    }
}