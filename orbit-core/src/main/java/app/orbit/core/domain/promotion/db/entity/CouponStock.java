package app.orbit.core.domain.promotion.db.entity;

import app.orbit.core.domain.promotion.exception.PromotionException;
import app.orbit.core.domain.promotion.exception.type.PromotionExceptionResultType;
import app.orbit.core.global.db.rds.meta.DomainEntityValue;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 쿠폰 재고 클래스
 */
@Getter
@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CouponStock implements DomainEntityValue {

    /**
     * 쿠폰 수량 [쿠폰 발행 수량]
     */
    private Integer quantity;

    /**
     * 쿠폰 잔여 수량
     */
    private Integer quantityLeft;

    /**
     * 쿠폰 재고를 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public CouponStock(Integer quantity, Integer quantityLeft) {
        this.quantity = quantity;
        this.quantityLeft = quantityLeft;
    }

    /**
     * 쿠폰 재고를 생성한다.
     */
    public static CouponStock create(Integer quantity) {
        return CouponStock.builder()
                .quantity(quantity)
                .quantityLeft(quantity)
                .build();
    }

    /**
     * 쿠폰 잔여 수량을 감소시킨다.
     */
    public void decreaseQuantityLeft() {
        this.validateQuantityLeft();
        this.quantityLeft = this.quantityLeft - 1;
    }

    /**
     * 쿠폰 잔여 수량을 검증한다.
     */
    public void validateQuantityLeft() {
        if (this.quantityLeft < 1) {
            throw new PromotionException(PromotionExceptionResultType.COUPON_PROMOTION_STOCK_NOT_LEFT);
        }
    }
}