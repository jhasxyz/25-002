package app.orbit.core.domain.promotion.db.repository;

import app.orbit.core.domain.promotion.db.entity.CouponPromotion;
import app.orbit.core.domain.promotion.db.repository.query.CouponPromotionQueryRepository;
import app.orbit.core.domain.promotion.exception.PromotionException;
import app.orbit.core.domain.promotion.exception.type.PromotionExceptionResultType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * 쿠폰 프로모션 쿼리 핸들러 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class CouponPromotionQuery {
    private final CouponPromotionQueryRepository couponPromotionQueryRepository;

    /**
     * 쿠폰 프로모션을 저장한다.
     */
    @Transactional
    public CouponPromotion querySave(CouponPromotion couponPromotion) {
        return couponPromotionQueryRepository.save(couponPromotion);
    }

    /**
     * 쿠폰 프로모션을 확인한다.
     */
    @Transactional(readOnly = true)
    public Boolean queryGetCouponPromotionExistenceByCouponPromotionNumber(String couponNumber) {
        return couponPromotionQueryRepository.getCouponPromotionExistenceByCouponPromotionNumber(couponNumber);
    }

    /**
     * 쿠폰 프로모션을 조회한다.
     */
    @Transactional(readOnly = true)
    public CouponPromotion queryGetCouponPromotionByCouponPromotionNumber(String couponPromotionNumber) {
        return couponPromotionQueryRepository.getCouponPromotionByCouponPromotionNumber(couponPromotionNumber).orElseThrow(() -> new PromotionException(PromotionExceptionResultType.COUPON_PROMOTION_NOT_EXISTED));
    }
}