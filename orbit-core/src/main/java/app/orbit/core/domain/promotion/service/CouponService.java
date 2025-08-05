package app.orbit.core.domain.promotion.service;

import app.orbit.core.domain.promotion.db.entity.Coupon;
import app.orbit.core.domain.promotion.db.entity.CouponPromotion;

/**
 * 쿠폰 서비스 인터페이스
 */
public interface CouponService {

    /**
     * 쿠폰을 생성한다. [+ RedissonLock]
     */
    Coupon createCoupon(
        CouponPromotion couponPromotion,
        Coupon coupon
    );

    /**
     * 쿠폰을 사용한다. [+ RedissonLock]
     */
    Coupon useCoupon(
        Long userId,
        Long couponId
    );

    /**
     * 쿠폰을 사용 취소한다. [+ RedissonLock]
     */
    Coupon useCancelCoupon(
        Long userId,
        Long couponId
    );
}