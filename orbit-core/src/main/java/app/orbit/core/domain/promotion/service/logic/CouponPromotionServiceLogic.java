package app.orbit.core.domain.promotion.service.logic;

import app.orbit.core.domain.promotion.db.entity.CouponPromotion;
import app.orbit.core.domain.promotion.service.CouponPromotionService;
import app.orbit.core.domain.promotion.db.repository.CouponPromotionQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 쿠폰 프로모션 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CouponPromotionServiceLogic implements CouponPromotionService {
    private final CouponPromotionQuery couponPromotionQuery;

    @Override
    @Transactional
    public CouponPromotion createCouponPromotion(CouponPromotion couponPromotion) {
        couponPromotion.validateCouponDiscountValue(couponPromotion.getDiscount());

        return couponPromotionQuery.querySave(couponPromotion);
    }
}