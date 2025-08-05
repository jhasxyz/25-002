package app.orbit.core.domain.promotion.db.repository.query;

import app.orbit.core.domain.promotion.db.entity.Coupon;
import app.orbit.core.domain.promotion.db.repository.querydsl.CouponQuerydslRepository;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 쿠폰 쿼리 인터페이스
 */
public interface CouponQueryRepository extends JpaRepository<Coupon, Long>, CouponQuerydslRepository {
    // ...
}