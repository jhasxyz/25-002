package app.orbit.core.domain.order.db.entity;

import app.orbit.core.global.db.rds.meta.DomainEntityValue;
import app.orbit.core.global.db.rds.model.Money;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 주문 결제 클래스
 */
@Getter
@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OrderPayment implements DomainEntityValue {

    /**
     * 주문 결제 금액
     */
    @Embedded
    private Money amount;

    /**
     * 주문 결제 상품 금액
     */
    @Embedded
    private Money productAmount;

    /**
     * 주문 결제 상품 할인 금액
     */
    @Embedded
    private Money productDiscountAmount;

    /**
     * 주문 결제를 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public OrderPayment(Money amount, Money productAmount, Money productDiscountAmount) {
        this.amount = amount;
        this.productAmount = productAmount;
        this.productDiscountAmount = productDiscountAmount;
    }

    /**
     * 주문 결제를 생성한다.
     */
    public static OrderPayment create(Money amount, Money productAmount, Money productDiscountAmount) {
        return OrderPayment.builder()
                .amount(amount)
                .productAmount(productAmount)
                .productDiscountAmount(productDiscountAmount)
                .build();
    }
}