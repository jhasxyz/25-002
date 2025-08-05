package app.orbit.core.domain.promotion.service.logic;

import app.orbit.core.domain.promotion.db.entity.Coupon;
import app.orbit.core.domain.promotion.db.entity.CouponPromotion;
import app.orbit.core.domain.promotion.exception.PromotionException;
import app.orbit.core.domain.promotion.exception.type.PromotionExceptionResultType;
import app.orbit.core.domain.promotion.service.CouponService;
import app.orbit.core.domain.promotion.db.repository.CouponQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 쿠폰 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CouponServiceLogic implements CouponService {
    private final CouponQuery couponQuery;

    @Override
    @Transactional
    public Coupon createCoupon(CouponPromotion couponPromotion, Coupon coupon) {
        // 쿠폰 발급 여부를 확인한다.
        if (couponQuery.queryExistCouponByUserIdAndCouponPromotionId(coupon.getUser().getId(), couponPromotion.getId())) {
            throw new PromotionException(PromotionExceptionResultType.COUPON_ALREADY_ISSUED);
        }

        // 쿠폰 프로모션 조건을 확인한다. [날짜]
        couponPromotion.validateCouponIssuePeriod();
        // 쿠폰을 발급한다.
        couponPromotion.issueCoupon();

        return couponQuery.querySave(coupon);
    }

    @Override
    @Transactional
    public Coupon useCoupon(Long userId, Long couponId) {
        // 쿠폰을 조회한다.
        Coupon coupon = couponQuery.queryGetCouponByCouponId(couponId);
        // 쿠폰 발급 회원 여부를 확인한다.
        coupon.validateUse(userId);
        // 쿠폰을 사용한다.
        coupon.updateByCouponUse();

        return coupon;
    }

    @Override
    @Transactional
    public Coupon useCancelCoupon(Long userId, Long couponId) {
        // 쿠폰을 조회한다.
        Coupon coupon = couponQuery.queryGetCouponByCouponId(couponId);
        // 쿠폰 발급 회원 여부를 확인한다.
        coupon.validateUse(userId);
        // 쿠폰을 사용 취소한다.
        coupon.updateByCouponUseCancel();

        return coupon;
    }
}