package app.orbit.core.domain.order.db;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.entity.OrderProduct;
import app.orbit.core.domain.order.exception.OrderException;
import app.orbit.core.domain.order.exception.type.OrderExceptionResultType;
import app.orbit.core.domain.product.db.entity.Option;
import app.orbit.core.domain.product.db.entity.Product;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.product.db.repository.ProductGroupQuery;
import app.orbit.core.domain.ticket.db.repository.TicketQuery;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.global.db.rds.model.Money;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Objects;

/**
 * 주문 유효성 검증 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OrderValidator {
    private final TicketQuery ticketQuery;
    private final ProductGroupQuery productGroupQuery;

    /**
     * 주문 생성을 검증한다.
     */
    public void validateCreateOrder(Order order) {
        // 상품을 가져온다.
        Product product = order.getOrderProduct().getProduct();
        // 상품 그룹을 가져온다.
        ProductGroup productGroup = product.getProductGroup();

        // 상품 그룹 조건을 검증한다. [상품 그룹 상태]
        this.validateProductGroupIsNotDisplayed(productGroup);
        // 상품 그룹 조건을 검증한다. [상품 그룹 날짜]
        this.validateProductGroupIsOrderableDateNotPassed(productGroup);
        // 상품 조건을 검증한다. [상품 종류 제한]
        this.validateProductTypeIsNotExceeded(order);
        // 상품 조건을 검증한다. [상품 재고 제한]
        this.validateProductQuantityIsNotExceeded(order, product);
        // 상품 조건을 검증한다. [상품 수량 제한]
        this.validateProductQuantityLimitIsNotExceeded(order, product);
        // 옵션 조건을 검증한다. [옵션 선택]
        this.validateOptionChoices(order, product);
    }

    /**
     * 주문 완료 수정을 검증한다.
     */
    public void validateCompleteOrder(Order order) {
        // 상품을 가져온다.
        Product product = order.getOrderProduct().getProduct();
        // 상품 그룹을 가져온다.
        ProductGroup productGroup = product.getProductGroup();

        // 상품 그룹 조건을 검증한다. [상품 그룹 상태]
        this.validateProductGroupIsNotDisplayed(productGroup);
        // 상품 그룹 조건을 검증한다. [상품 그룹 날짜]
        this.validateProductGroupIsOrderableDateNotPassed(productGroup);
        // 상품 조건을 검증한다. [상품 재고 제한]
        this.validateProductQuantityIsNotExceeded(order, product);
        // 상품 조건을 검증한다. [상품 수량 제한]
        this.validateProductQuantityLimitIsNotExceeded(order, product);
        // 옵션 조건을 검증한다. [옵션 선택]
        this.validateOptionChoices(order, product);
    }

    /**
     * 주문 취소 수정을 검증한다.
     */
    public void validateCancelOrder(Order order) {
        // 상품 그룹을 가져온다.
        ProductGroup productGroup = order.getProductGroup();

        // 상품 그룹 조건을 검증한다. [상품 그룹 상태]
        this.validateProductGroupIsNotDisplayed(productGroup);
        // 상품 그룹 조건을 검증한다. [상품 그룹 날짜]
        this.validateProductGroupIsOrderableDateNotPassed(productGroup);
    }

    /**
     * 상품 그룹 조건을 검증한다.
     * - 전시 중 이외 상태인 경우 주문할 수 없다.
     */
    public void validateProductGroupIsNotDisplayed(ProductGroup productGroup) {
        productGroup.validateIsNotDisplayed();
    }

    /**
     * 상품 그룹 조건을 검증한다.
     * - 주문 가능한 날짜가 지난 경우 주문할 수 없다.
     */
    public void validateProductGroupIsOrderableDateNotPassed(ProductGroup productGroup) {
        productGroup.validateIsOrderableDateNotPassed();
    }

    /**
     * 상품 조건을 검증한다.
     * - 재고가 부족한 경우 주문할 수 없다.
     */
    public void validateProductQuantityIsNotExceeded(Order order, Product product) {
        product.validateOrderQuantity(order.getProductQuantitySum());
    }

    /**
     * 상품 조건을 검증한다.
     * - 기존의 주문을 포함하여 주문 가능한 수량을 초과한 경우 주문할 수 없다.
     */
    public void validateProductQuantityLimitIsNotExceeded(Order order, Product product) {
        int ticketQuantity = ticketQuery.queryGetTicketCountByUserIdAndProductId(order.getUser().getId(), product.getId());

        product.validateOrderQuantityLimit(ticketQuantity + order.getProductQuantitySum());
    }

    /**
     * 상품 조건을 검증한다.
     * - 1개의 상품 종류만 주문할 수 있다.
     */
    public void validateProductTypeIsNotExceeded(Order order) {
        // 중복을 제외한 주문 상품 ID 목록을 가져온다.
        List<Long> productIds = order.getProductIds();

        if (productIds.size() != 1) {
            throw new OrderException(OrderExceptionResultType.ORDER_PRODUCT_NOT_VALID);
        }
    }

    /**
     * 옵션 조건을 검증한다.
     */
    public void validateOptionChoices(Order order, Product product) {
        // 주문 상품 목록을 가져온다.
        List<OrderProduct> orderProducts = order.getOrderProducts();
        // 옵션 그룹 ID 목록을 가져온다.
        List<Long> productOptionGroupIds = product.getOptionGroupIds();

        orderProducts.forEach(orderProduct -> {
            if (!Objects.equals(this.getOptionGroupIds(orderProduct), productOptionGroupIds)) {
                throw new OrderException(OrderExceptionResultType.ORDER_PRODUCT_OPTION_NOT_VALID);
            }
        });
    }

    /**
     * 주문을 완료할 수 있는지 검증한다.
     */
    public void validateOrderCanCompletable(Order order, Boolean isPriceFree) {
        if (isPriceFree == true) {
            // 주문 조건을 검증한다. [주문 금액]
            this.validateOrderIsPaymentRequired(order);
        }
        // 주문 완료 조건을 검증한다. [주문 상태]
        this.validateOrderIsReady(order);
        // 주문 완료 조건을 검증한다.
        this.validateCompleteOrder(order);
    }

    /**
     * 주문을 취소할 수 있는지 검증한다.
     */
    public void validateOrderCanCancelable(Order order) {
        // 주문 취소 조건을 검증한다. [주문 상태]
        this.validateOrderIsPaid(order);
        // 주문 취소 조건을 검증한다. [환불 가능 날짜]
        this.validateOrderRefundableDateIsNotPassed(order);
        // 주문 취소 조건을 검증한다.
        this.validateCancelOrder(order);
    }

    /**
     * 주문을 환불할 수 있는지 검증한다.
     */
    public void validateOrderCanRefundable(Order order) {
        // 주문 취소 조건을 검증한다. [주문 상태]
        this.validateOrderIsPaid(order);
        // 주문 취소 조건을 검증한다. [환불 가능 날짜]
        this.validateOrderRefundableDateIsNotPassed(order);
        // 주문 취소 조건을 검증한다.
        this.validateCancelOrder(order);
    }

    /**
     * 주문 조건을 검증한다.
     * - 결제가 필요한 주문은 무료 주문에 해당되지 않는다.
     */
    public void validateOrderIsPaymentRequired(Order order) {
        if (order.isPaymentRequired()) {
            throw new OrderException(OrderExceptionResultType.ORDER_PAYMENT_REQUIRED);
        }
    }

    /**
     * 주문 완료 조건을 검증한다.
     * - 주문 준비 상태가 아닌 주문은 완료할 수 없다.
     */
    public void validateOrderIsReady(Order order) {
        if (!order.getStateType().isReady()) {
            throw new OrderException(OrderExceptionResultType.ORDER_NOT_READY_STATE);
        }
    }

    /**
     * 주문 취소 조건을 검증한다.
     * - 주문 결제 완료 상태가 아닌 주문은 취소 또는 환불할 수 없다.
     */
    public void validateOrderIsPaid(Order order) {
        if (!(order.getStateType().isPayCompleted())) {
            throw new OrderException(OrderExceptionResultType.ORDER_NOT_CANCELABLE);
        }
    }

    /**
     * 주문 취소 조건을 검증한다.
     * - 환불 가능한 날짜가 지난 경우 주문을 취소할 수 없다.
     */
    public void validateOrderRefundableDateIsNotPassed(Order order) {
        if (!this.isOrderRefundableDateNotPassed(order)) {
            throw new OrderException(OrderExceptionResultType.ORDER_PAYMENT_REFUNDABLE_DATE_ALREADY_PASSED);
        }
    }

    /**
     * 주문 회원을 검증한다.
     */
    public void validateOrderUser(User user, Order order) {
        if (!order.getUser().getId().equals(user.getId())) {
            throw new OrderException(OrderExceptionResultType.ORDER_USER_NOT_MATCH);
        }
    }

    /**
     * 주문 완료 조건을 확인한다.
     * - 결제 금액과 요청된 결제 금액을 비교한다.
     */
    public void validateOrderIsSame(Order order, Money paymentAmount) {
        if (!order.getPaymentPrice().equals(paymentAmount)) {
            throw new OrderException(OrderExceptionResultType.ORDER_PAYMENT_AMOUNT_NOT_MATCH);
        }
    }

    /**
     * 환불 가능한 날짜 만료 여부를 확인한다.
     */
    public Boolean isOrderRefundableDateNotPassed(Order order) {
        List<ProductGroup> productGroups = productGroupQuery.queryGetProductGroupsByProductGroupIds(this.getProductGroupIds(order));

        return productGroups.stream().map(ProductGroup::isOrderRefundableDateNotPassed).reduce(Boolean.TRUE, (Boolean::logicalAnd));
    }

    /**
     * 상품 그룹 ID 목록을 가져온다.
     */
    private List<Long> getProductGroupIds(Order order) {
        return order.getOrderProducts().stream()
                .map(orderProduct -> orderProduct.getProduct().getProductGroup().getId())
                .toList();
    }

    /**
     * 옵션 그룹 ID 목록을 가져온다.
     */
    private List<Long> getOptionGroupIds(OrderProduct orderProduct) {
        List<Option> options = orderProduct.getOptions();
        
        return options.stream().map(option -> option.getOptionGroup().getId()).sorted().toList();
    }
}