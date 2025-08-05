package app.orbit.core.domain.promotion.db.repository;

import app.orbit.core.domain.promotion.db.entity.Coupon;
import app.orbit.core.domain.promotion.db.repository.query.CouponQueryRepository;
import app.orbit.core.domain.promotion.exception.PromotionException;
import app.orbit.core.domain.promotion.exception.type.PromotionExceptionResultType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * 쿠폰 쿼리 핸들러 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class CouponQuery {
    private final CouponQueryRepository couponQueryRepository;

    /**
     * 쿠폰을 저장한다.
     */
    @Transactional
    public Coupon querySave(Coupon coupon) {
        return couponQueryRepository.save(coupon);
    }

    /**
     * 쿠폰을 확인한다.
     */
    @Transactional(readOnly = true)
    public Boolean queryExistCouponByUserIdAndCouponPromotionId(Long userId, Long couponPromotionId) {
        return couponQueryRepository.getCouponExistenceByUserIdAndCouponPromotionId(userId, couponPromotionId);
    }

    /**
     * 쿠폰을 조회한다.
     */
    @Transactional(readOnly = true)
    public Coupon queryGetCouponByCouponId(Long couponId) {
        return couponQueryRepository.getCouponByCouponId(couponId).orElseThrow(() -> new PromotionException(PromotionExceptionResultType.COUPON_NOT_EXISTED));
    }

    /**
     * 쿠폰 목록을 조회한다.
     * - 해당 회원이 보유한 쿠폰 목록
     */
    @Transactional(readOnly = true)
    public List<Coupon> queryGetCouponsByUserId(Long userId) {
        return couponQueryRepository.getCouponsByUserId(userId);
    }
}