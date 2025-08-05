package app.orbit.core.domain.promotion.db.repository.querydsl;

import app.orbit.core.domain.promotion.db.entity.Coupon;
import java.util.List;
import java.util.Optional;

/**
 * 쿠폰 쿼리 인터페이스
 */
public interface CouponQuerydslRepository {

    /**
     * 쿠폰을 확인한다.
     */
    Boolean getCouponExistenceByUserIdAndCouponPromotionId(
        Long userId,
        Long couponPromotionId
    );

    /**
     * 쿠폰을 조회한다.
     */
    Optional<Coupon> getCouponByCouponId(
        Long couponId
    );

    /**
     * 쿠폰 목록을 조회한다.
     */
    List<Coupon> getCouponsByUserId(
        Long userId
    );
}