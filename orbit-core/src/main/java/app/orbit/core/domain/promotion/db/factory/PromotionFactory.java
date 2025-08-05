package app.orbit.core.domain.promotion.db.factory;

import app.orbit.core.domain.promotion.db.entity.Coupon;
import app.orbit.core.domain.promotion.db.entity.CouponPromotion;
import app.orbit.core.domain.promotion.db.entity.CouponPromotionPeriod;
import app.orbit.core.domain.promotion.db.entity.CouponStock;
import app.orbit.core.domain.promotion.db.factory.payload.CouponPromotionCreateDto;
import app.orbit.core.domain.user.db.entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 프로모션 관련 팩토리 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class PromotionFactory {

    /**
     * 쿠폰으로 변환한다.
     */
    public Coupon toCoupon(User user, CouponPromotion couponPromotion) {
        return Coupon.create(user, couponPromotion);
    }

    /**
     * 쿠폰 프로모션으로 변환한다.
     */
    public CouponPromotion toCouponPromotion(User user, CouponPromotionCreateDto couponPromotionDto) {
        return CouponPromotion.create(user, couponPromotionDto.name(), couponPromotionDto.number(), CouponStock.create(couponPromotionDto.stockQuantity()), CouponPromotionPeriod.create(couponPromotionDto.periodStartDateTime(), couponPromotionDto.periodStopDateTime()), couponPromotionDto.discount(), couponPromotionDto.discountRule(), couponPromotionDto.discountDateRule(), couponPromotionDto.discountType(), couponPromotionDto.discountTargetType());
    }
}