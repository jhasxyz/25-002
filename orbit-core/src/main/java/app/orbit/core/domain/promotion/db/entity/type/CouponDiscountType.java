package app.orbit.core.domain.promotion.db.entity.type;

import app.orbit.core.AppStatic;
import app.orbit.core.domain.promotion.exception.PromotionException;
import app.orbit.core.domain.promotion.exception.type.PromotionExceptionResultType;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 쿠폰 할인 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum CouponDiscountType {

    /**
     * 고정 가격 할인
     */
    FIXED_PRICE("FIXED_PRICE", "고정 가격"),

    /**
     * 고정 가격 비율 할인
     */
    FIXED_PRICE_RATE("FIXED_PRICE_RATE", "고정 가격 비율");

    private final String code;
    private final String content;

    public Boolean isFixedPrice() {
        return this == FIXED_PRICE;
    }

    public Boolean isFixedPriceRate() {
        return this == FIXED_PRICE_RATE;
    }

    public Boolean is(CouponDiscountType type) {
        return this == type;
    }

    /**
     * 할인 값 유효성을 검증한다.
     * @param value 할인 값 (정률: %, 정액: 원)
     */
    public void validateDiscountValue(int value) {
        if (this.isFixedPrice()) {
            if (value < AppStatic.FIXED_PRICE_MIN || value > AppStatic.FIXED_PRICE_MAX) {
                // 정액 할인은 1,000원 이상, 5,000원 이하만 가능하다.
                throw new PromotionException(PromotionExceptionResultType.COUPON_DISCOUNT_FIXED_PRICE_NOT_VALID);
            }
        } else if (this.isFixedPriceRate()) {
            if (value < AppStatic.FIXED_PRICE_RATE_MIN || value > AppStatic.FIXED_PRICE_RATE_MAX) {
                // 정률 할인은 1% 이상, 50% 이하만 가능하다.
                throw new PromotionException(PromotionExceptionResultType.COUPON_DISCOUNT_FIXED_PRICE_RATE_NOT_VALID);
            }
        } else {
            throw new PromotionException(PromotionExceptionResultType.COUPON_DISCOUNT_TYPE_NOT_VALID);
        }
    }
}