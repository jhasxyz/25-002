package app.orbit.core.domain.promotion.db.repository.query;

import app.orbit.core.domain.promotion.db.entity.CouponPromotion;
import app.orbit.core.domain.promotion.db.repository.querydsl.CouponPromotionQuerydslRepository;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 쿠폰 프로모션 쿼리 인터페이스
 */
public interface CouponPromotionQueryRepository extends JpaRepository<CouponPromotion, Long>, CouponPromotionQuerydslRepository {
    // ...
}