package app.orbit.core.domain.promotion.db.entity;

import app.orbit.core.domain.promotion.db.entity.type.CouponStateType;
import app.orbit.core.domain.promotion.exception.PromotionException;
import app.orbit.core.domain.promotion.exception.type.PromotionExceptionResultType;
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
import java.time.LocalDateTime;

/**
 * 쿠폰 클래스
 */
@Getter
@Entity
@Table(
    name = "coupon",
    indexes = {
        // @Index(name = "coupon_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "coupon_uk_1", columnNames = {"user_id", "coupon_promotion_id"}),
        // @UniqueConstraint(name = "coupon_uk_2", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Coupon extends AbstractEntity implements DomainEntity {

    /**
     * 쿠폰 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 쿠폰 상태 유형
     */
    @Enumerated(value = EnumType.STRING)
    private CouponStateType stateType;

    /**
     * 회원
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    /**
     * 쿠폰 프로모션
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private CouponPromotion couponPromotion;

    /**
     * 쿠폰을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public Coupon(User user, CouponPromotion couponPromotion, CouponStateType stateType) {
        this.user = user;
        this.couponPromotion = couponPromotion;
        this.stateType = stateType;
    }

    /**
     * 쿠폰을 생성한다.
     */
    public static Coupon create(User user, CouponPromotion couponPromotion) {
        return Coupon.builder()
                .user(user)
                .couponPromotion(couponPromotion)
                .stateType(CouponStateType.USE_N)
                .build();
    }

    /**
     * 할인 금액을 가져온다.
     */
    public Money getDiscountAmount(Money orderAmount) {
        // 정액 할인을 적용한다.
        if (this.couponPromotion.getDiscountType().isFixedPrice()) {
            // return this.getValidatedDiscountAmount(orderAmount, orderAmount.minus(Money.create(couponPromotion.getDiscount())), couponPromotion.getDiscountRule());
            return this.validateDiscountAmount(orderAmount, Money.create(couponPromotion.getDiscount()), couponPromotion.getDiscountRule());
        }

        // 정률 할인을 적용한다.
        if (this.couponPromotion.getDiscountType().isFixedPriceRate()) {
            return this.validateDiscountAmount(orderAmount, orderAmount.multiply(Money.create(couponPromotion.getDiscount() * 0.01)), couponPromotion.getDiscountRule());
        }

        throw new PromotionException(PromotionExceptionResultType.COUPON_DISCOUNT_TYPE_NOT_VALID);
    }

    /**
     * 할인 금액을 검증하고 가져온다.
     */
    public Money validateDiscountAmount(Money orderAmount, Money discountAmount, Integer discountRuleAmount) {
        // 주문 금액이 할인 금액보다 작은 경우
        if (orderAmount.isLessThan(discountAmount)) {
            throw new PromotionException(PromotionExceptionResultType.ORDER_AMOUNT_NOT_LESS_THEN_DISCOUNT_AMOUNT);
        }

        // 주문 금액이 할인 기준 금액보다 작은 경우
        if (orderAmount.isLessThan(Money.create(discountRuleAmount))) {
            throw new PromotionException(PromotionExceptionResultType.ORDER_AMOUNT_NOT_LESS_THEN_DISCOUNT_RULE_AMOUNT);
        }

        return discountAmount;
    }

    /**
     * 쿠폰(정액)을 적용한 할인 금액을 계산한다.
     */
    // public Money calculateDiscountAmountByFixedPrice(Money orderAmount, Integer discountAmount) {
    //     return orderAmount.minus(Money.create(discountAmount));
    // }

    /**
     * 쿠폰(정률)을 적용한 할인 금액을 계산한다.
     */
    // public Money calculateDiscountAmountByFixedPriceRate(Money orderAmount, Integer discountRate) {
    //     return orderAmount.multiply(Money.create(discountRate * 0.01));
    // }

    /**
     * 쿠폰을 사용할 수 있는지 확인한다.
     */
    public Boolean isUsable() {
        return !LocalDateTime.now().isAfter(this.getCreateDateTime().plusDays(this.getCouponPromotion().getDiscountDateRule()));
    }

    /**
     * 쿠폰을 사용할 수 있는 기한을 가져온다.
     */
    public LocalDateTime getUsableDateTime() {
        return this.getCreateDateTime().plusDays(this.getCouponPromotion().getDiscountDateRule());
    }

    /**
     * 쿠폰 사용을 검증한다.
     */
    public void validateUse(Long userId) {
        if (!this.user.getId().equals(userId)) {
            throw new PromotionException(PromotionExceptionResultType.COUPON_ISSUE_USER_NOT_MATCH);
        }
    }

    /**
     * 쿠폰을 사용한다.
     */
    public void updateByCouponUse() {
        if (this.stateType.isUseY()) {
            throw new PromotionException(PromotionExceptionResultType.COUPON_ALREADY_USED);
        }

        this.updateStateType(CouponStateType.USE_Y);
    }

    /**
     * 쿠폰 사용을 복구한다.
     */
    public void updateByCouponUseCancel() {
        if (this.stateType.isUseN()) {
            throw new PromotionException(PromotionExceptionResultType.COUPON_ALREADY_USE_CANCELED);
        }

        this.updateStateType(CouponStateType.USE_N);
    }

    /**
     * 쿠폰 상태 유형을 수정한다.
     */
    public void updateStateType(CouponStateType stateType) {
        this.stateType = stateType;
    }
}