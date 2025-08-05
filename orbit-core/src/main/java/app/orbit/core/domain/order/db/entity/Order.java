package app.orbit.core.domain.order.db.entity;

import app.orbit.core.AppStatic;
import app.orbit.core.domain.cart.db.entity.Cart;
import app.orbit.core.domain.order.db.OrderValidator;
import app.orbit.core.domain.order.db.entity.type.OrderStateType;
import app.orbit.core.domain.order.event.OrderCancelEvent;
import app.orbit.core.domain.order.event.OrderCompleteEvent;
import app.orbit.core.domain.order.event.OrderCreateEvent;
import app.orbit.core.domain.order.exception.OrderException;
import app.orbit.core.domain.order.exception.type.OrderExceptionResultType;
import app.orbit.core.domain.order.service.helper.OrderUtils;
import app.orbit.core.domain.product.db.entity.Product;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.promotion.db.entity.Coupon;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.global.db.rds.entity.AbstractEntity;
import app.orbit.core.global.db.rds.meta.DomainEntity;
import app.orbit.core.global.db.rds.model.Money;
import app.orbit.core.global.event.EventPublisher;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * 주문 클래스
 */
@Getter
@Entity
@Table(
    name = "order",
    indexes = {
        // @Index(name = "order_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "order_uk_1", columnNames = {"code"}),
        @UniqueConstraint(name = "order_uk_2", columnNames = {"number"}),
        // @UniqueConstraint(name = "order_uk_3", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Order extends AbstractEntity implements DomainEntity {

    /**
     * 주문 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 주문 코드
     */
    @Column(nullable = false)
    private String code;

    /**
     * 주문 이름
     */
    @Column(nullable = false)
    private String name;

    /**
     * 주문 번호
     */
    @Column(nullable = true)
    private String number;

    /**
     * 주문 결제
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount.amount", column = @Column(name = "payment_amount", nullable = false)),
        @AttributeOverride(name = "productAmount.amount", column = @Column(name = "payment_product_amount", nullable = false)),
        @AttributeOverride(name = "productDiscountAmount.amount", column = @Column(name = "payment_product_discount_amount", nullable = false)),
    })
    private OrderPayment payment;

    /**
     * 주문 결제 대행
     * - PG 결제 승인 이후에 유효한 값으로 저장된다.
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "key", column = @Column(name = "payment_gateway_key", nullable = false)),
        @AttributeOverride(name = "method", column = @Column(name = "payment_gateway_method", nullable = false)),
        @AttributeOverride(name = "provider", column = @Column(name = "payment_gateway_provider", nullable = false)),
        @AttributeOverride(name = "receipt", column = @Column(name = "payment_gateway_receipt", nullable = false)),
    })
    private OrderPaymentGateway paymentGateway;

    /**
     * 주문 결제 시점 [PG 결제 이후 수정]
     */
    @Column(nullable = true)
    private LocalDateTime payDateTime;

    /**
     * 주문 결제 취소 시점 [PG 결제 취소 이후 수정]
     */
    @Column(nullable = true)
    private LocalDateTime payCancelDateTime;

    /**
     * 주문 상태 유형
     */
    @Enumerated(value = EnumType.STRING)
    private OrderStateType stateType;

    /**
     * 회원
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    /**
     * 쿠폰
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private Coupon coupon;

    /**
     * 상품 그룹
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private ProductGroup productGroup;

    /**
     * 주문 상품 목록
     */
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "order")
    private final List<OrderProduct> orderProducts = new ArrayList<>();

    /**
     * 주문 생성을 전처리한다.
     */
    @PrePersist
    public void prePersist() {
        this.code = OrderUtils.createOrderCode();
    }

    /**
     * 주문 생성을 후처리한다.
     */
    @PostPersist
    public void postPersist() {
        this.number = OrderUtils.createOrderNumber(this.id);

        EventPublisher.set(OrderCreateEvent.create(this.id, this.user.getId(), (this.hasCoupon() ? this.coupon.getId() : null), this.hasCoupon()));
    }

    /**
     * 주문을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public Order(User user, Coupon coupon, ProductGroup productGroup, String code, String name, String number, OrderPayment payment, OrderPaymentGateway paymentGateway, LocalDateTime payDateTime, LocalDateTime payCancelDateTime, OrderStateType stateType) {
        this.user = user;
        this.coupon = coupon;
        this.productGroup = productGroup;
        this.code = code;
        this.name = name;
        this.number = number;
        this.payment = payment;
        this.paymentGateway = paymentGateway;
        this.payDateTime = payDateTime;
        this.payCancelDateTime = payCancelDateTime;
        this.stateType = stateType;
    }

    /**
     * 주문을 생성한다.
     */
    public static Order create(Cart cart, Product product, OrderValidator orderValidator) {
        // 주문을 생성한다.
        Order order = Order.builder()
                .user(cart.getUser())
                .productGroup(product.getProductGroup())
                .name(cart.getName())
                .paymentGateway(OrderPaymentGateway.create())
                .stateType(OrderStateType.READY)
                .build();
        // 주문 상품 목록을 생성한다.
        List<OrderProduct> orderProducts = cart.getCartProducts().stream().map(OrderProduct::create).toList();
        // 주문과 주문 상품 목록의 연관 관계를 지정한다.
        for (OrderProduct orderProduct : orderProducts) {
            order.addOrderProduct(orderProduct);
        }
        // 주문 생성을 검증한다.
        orderValidator.validateCreateOrder(order);
        order.updatePayment();

        return order;
    }

    /**
     * 주문을 생성한다.
     */
    public static Order create(Cart cart, Product product, Coupon coupon, OrderValidator orderValidator) {
        // 결제가 필요하지 않은 주문은 쿠폰을 적용할 수 없다.
        if (!cart.isPaymentRequired()) {
            throw new OrderException(OrderExceptionResultType.ORDER_PAYMENT_NOT_REQUIRED);
        }

        List<OrderProduct> orderProducts = cart.getCartProducts().stream().map(OrderProduct::create).toList();

        Order order = Order.builder()
                .user(cart.getUser())
                .productGroup(product.getProductGroup())
                .name(cart.getName())
                .paymentGateway(OrderPaymentGateway.create())
                .stateType(OrderStateType.READY)
                .build();

        order.applyCoupon(coupon);

        for (OrderProduct orderProduct : orderProducts) {
            order.addOrderProduct(orderProduct);
        }

        order.validateOrderPaymentAmount(cart.getProductPriceSum());
        order.updatePayment();
        
        return order;
    }

    /**
     * [완성]
     */
    public void validateOrderPaymentAmount(Money orderAmount) {
        Money orderPaymentAmount = orderAmount.minus(Money.create(this.coupon.getCouponPromotion().getDiscount()));

        // 0원 결제는 무료 결제 처리, 최소 금액 미만의 결제는 PG 결제를 할 수 없다.
        if (!orderPaymentAmount.equals(Money.ZERO) && orderPaymentAmount.isLessThan(Money.create(AppStatic.PAYMENT_PRICE_MIN))) {
            throw new OrderException(OrderExceptionResultType.ORDER_PAYMENT_AMOUNT_NOT_VALID);
        }
    }

    /**
     * 결제 가격을 가져온다. [주문 가격 합계 - 결제 할인 가격]
     */
    public Money getPaymentPrice() {
        return this.getProductPriceSum().minus(this.getProductDiscountPrice());
    }

    /**
     * 상품 할인 가격을 가져온다.
     */
    public Money getProductDiscountPrice() {
        if (this.coupon == null) {
            return Money.ZERO;
        }

        return this.coupon.getDiscountAmount(this.getProductPriceSum());
    }

    /**
     * 주문 환불 가능 날짜를 가져온다.
     * - 상품 프로그램 기간 중 마감 날짜 이전까지만 환불할 수 있다.
     */
    public LocalDate getRefundableDate() {
        return this.productGroup.getProductProgram().getPeriod().getStopDate().minusDays(1L);
    }

    /**
     * 주문 환불 가능 여부를 가져온다.
     */
    public Boolean isRefundable() {
        return LocalDate.now().isBefore(this.getRefundableDate()) ? this.stateType.isOrderCancelable() : Boolean.FALSE;
    }

    /**
     * 주문을 수정한다.
     * - 무료 결제 주문 완료
     */
    public void updateByOrderCompleted(User user, OrderValidator orderValidator) {
        orderValidator.validateOrderUser(user, this);
        orderValidator.validateOrderCanCompletable(this, true);
        this.updatePaymentDateTime(LocalDateTime.now());
        this.updateStateType(OrderStateType.PAY_COMPLETED);
        this.publishOrderCompleteEvent();
    }

    /**
     * 주문을 수정한다.
     * - 유료 결제 주문 완료
     */
    public void updateByOrderCompleted(OrderPaymentGateway orderPaymentGateway, LocalDateTime orderPaymentGatewayConfirmDateTime, OrderValidator orderValidator) {
        orderValidator.validateOrderCanCompletable(this, false);
        this.updatePaymentDateTime(orderPaymentGatewayConfirmDateTime);
        this.updatePaymentGateway(orderPaymentGateway);
        this.updateStateType(OrderStateType.PAY_COMPLETED);
        this.publishOrderCompleteEvent();
    }

    /**
     * 주문을 수정한다.
     * - 회원에 의한 주문 취소
     */
    public void updateByOrderCanceled(User user, OrderValidator orderValidator) {
        orderValidator.validateOrderUser(user, this);
        orderValidator.validateOrderCanRefundable(this);
        this.updateStateType(OrderStateType.CANCELED_BY_USER);
        this.updatePaymentCancelDateTime(LocalDateTime.now());
        EventPublisher.set(OrderCancelEvent.create(
                this.id,
                this.code,
                this.name,
                this.number,
                this.isPaymentRequired() ? this.getPaymentGateway().getKey() : null,
                this.getPaymentGateway().getMethod(),
                this.stateType,
                this.user.getId(),
                this.user.getName(),
                this.user.getProfile().getName(),
                this.user.getProfile().getEmail(),
                this.getCoupon().getId(),
                this.hasCoupon(),
                this.getOrderProduct().getId()
        ));
    }

    /**
     * 주문을 수정한다.
     * - 파트너 회원에 의한 주문 취소
     */
    public void updateByOrderCanceled(OrderValidator orderValidator) {
        orderValidator.validateOrderCanCancelable(this);
        this.updateStateType(OrderStateType.CANCELED_BY_PARTNER_USER);
        this.updatePaymentCancelDateTime(LocalDateTime.now());
        EventPublisher.set(OrderCancelEvent.create(
                this.id,
                this.code,
                this.name,
                this.number,
                this.isPaymentRequired() ? this.getPaymentGateway().getKey() : null,
                this.getPaymentGateway().getMethod(),
                this.stateType,
                this.user.getId(),
                this.user.getName(),
                this.user.getProfile().getName(),
                this.user.getProfile().getEmail(),
                this.getCoupon().getId(),
                this.hasCoupon(),
                this.getOrderProduct().getId()
        ));
    }

    /**
     * 주문을 수정한다.
     * - 주문 실패
     */
    public void updateByOrderFailed() {
        this.updateStateType(OrderStateType.FAILED);
    }

    /**
     * 주문 완료 이벤트를 발행한다.
     * - 주문을 완료할 수 있을 때 이벤트를 발행한다.
     */
    private void publishOrderCompleteEvent() {
        if (this.stateType.isPayCompleted()) {
            EventPublisher.set(OrderCompleteEvent.create(
                    this.id,
                    this.code,
                    this.name,
                    this.number,
                    this.isPaymentRequired() ? this.getPaymentGateway().getKey() : null,
                    this.getPaymentGateway().getMethod(),
                    this.getPayment().getAmount().intValue(),
                    this.getPayment().getProductAmount().intValue(),
                    this.getPayment().getProductDiscountAmount().intValue(),
                    this.user.getId(),
                    this.user.getName(),
                    this.user.getProfile().getName(),
                    this.user.getProfile().getEmail(),
                    this.getOrderProduct().getProduct().getId()
            ));
        }
    }

    /**
     * 주문 결제를 수정한다.
     */
    public void updatePayment() {
        // 결제 금액(상품 금액 - 상품 할인 금액), [상품 금액], 상품 할인 금액
        this.payment = OrderPayment.create(this.getPaymentPrice(), this.getProductPriceSum(), this.getProductDiscountPrice());
    }

    /**
     * 주문 결제 대행을 수정한다.
     */
    public void updatePaymentGateway(OrderPaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    /**
     * 주문 결제 시점을 수정한다.
     */
    public void updatePaymentDateTime(LocalDateTime payDateTime) {
        this.payDateTime = payDateTime;
    }

    /**
     * 주문 결제 취소 시점을 수정한다.
     */
    public void updatePaymentCancelDateTime(LocalDateTime payCancelDateTime) {
        this.payCancelDateTime = payCancelDateTime;
    }

    /**
     * 주문 상태를 수정한다.
     */
    public void updateStateType(OrderStateType stateType) {
        this.stateType = stateType;
    }

    /**
     * 쿠폰 적용 여부를 확인한다.
     */
    public Boolean hasCoupon() {
        return this.coupon != null;
    }

    /**
     * 쿠폰을 적용한다.
     */
    public void applyCoupon(Coupon coupon) {
        this.coupon = coupon;
    }

    /**
     * 쿠폰을 적용 취소한다.
     */
    public void applyCancelCoupon() {
        this.coupon = null;
    }

    /**
     * 상품 목록 가격 합계를 가져온다.
     */
    public Money getProductPriceSum() {
        return this.orderProducts.stream().map(OrderProduct::getPriceSum).reduce(Money.ZERO, Money::plus);
    }

    /**
     * 상품 목록 수량 합계를 가져온다.
     */
    public Integer getProductQuantitySum() {
        return this.orderProducts.stream().map(OrderProduct::getQuantity).reduce(0, Integer::sum);
    }

    /**
     * 주문 결제 필요 여부를 확인한다.
     * - 주문 상품 목록 가격 합계가 0원보다 클 경우, 결제가 필요하다.
     */
    public Boolean isPaymentRequired() {
        return Money.ZERO.isLessThan(this.getPaymentPrice());
    }

    /**
     * 주문 상품을 가져온다.
     * - 주문 상품 목록에서 1번째 주문 상품을 가져온다.
     */
    public OrderProduct getOrderProduct() {
        return this.orderProducts.stream().min(Comparator.comparing(orderProduct -> orderProduct.getProduct().getId())).orElseThrow(() -> new OrderException(OrderExceptionResultType.ORDER_PRODUCT_NOT_EXISTED));
    }

    /**
     * 주문 상품 목록에서 상품 ID 목록을 가져온다.
     */
    public List<Long> getProductIds() {
        return this.orderProducts.stream().map(orderProduct -> orderProduct.getProduct().getId()).distinct().toList();
    }

    /**
     * 주문 상품을 추가한다.
     */
    public void addOrderProduct(OrderProduct orderProduct) {
        this.orderProducts.add(orderProduct);
        orderProduct.updateOrder(this);
    }
}