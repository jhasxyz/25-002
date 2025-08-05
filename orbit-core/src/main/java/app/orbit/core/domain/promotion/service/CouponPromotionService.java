package app.orbit.core.domain.promotion.service;

import app.orbit.core.domain.promotion.db.entity.CouponPromotion;

/**
 * 쿠폰 프로모션 서비스 인터페이스
 */
public interface CouponPromotionService {

    /**
     * 쿠폰 프로모션을 생성한다.
     */
    CouponPromotion createCouponPromotion(
        CouponPromotion couponPromotion
    );
}