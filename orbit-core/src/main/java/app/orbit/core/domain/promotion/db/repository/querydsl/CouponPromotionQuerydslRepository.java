package app.orbit.core.domain.promotion.db.repository.querydsl;

import app.orbit.core.domain.promotion.db.entity.CouponPromotion;
import java.util.Optional;

/**
 * 쿠폰 프로모션 쿼리 인터페이스
 */
public interface CouponPromotionQuerydslRepository {

    /**
     * 쿠폰 프로모션을 확인한다.
     */
    Boolean getCouponPromotionExistenceByCouponPromotionNumber(
        String couponPromotionNumber
    );

    /**
     * 쿠폰 프로모션을 조회한다.
     */
    Optional<CouponPromotion> getCouponPromotionByCouponPromotionNumber(
        String couponPromotionNumber
    );
}