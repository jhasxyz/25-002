package app.orbit.core.domain.promotion.db.repository.querydsl.logic;

import app.orbit.core.domain.promotion.db.entity.Coupon;
import app.orbit.core.domain.promotion.db.entity.QCoupon;
import app.orbit.core.domain.promotion.db.repository.querydsl.CouponQuerydslRepository;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

/**
 * 쿠폰 쿼리 클래스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@SuppressWarnings(value = {"ALL"})
public class CouponQuerydslRepositoryLogic implements CouponQuerydslRepository {
    private final JPAQueryFactory queryFactory;
    private final QCoupon coupon = QCoupon.coupon;

    @Override
    @Transactional(readOnly = true)
    public Boolean getCouponExistenceByUserIdAndCouponPromotionId(Long userId, Long couponPromotionId) {
        Integer queryResult = queryFactory.selectOne().from(coupon)
                .where(coupon.user.id.eq(userId), coupon.couponPromotion.id.eq(couponPromotionId))
                .fetchFirst();

        return queryResult != null;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Coupon> getCouponByCouponId(Long couponId) {
        Coupon queryResult = queryFactory.select(coupon).from(coupon)
                .where(coupon.id.eq(couponId))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Coupon> getCouponsByUserId(Long userId) {
        List<Coupon> queryResults = queryFactory.select(coupon).from(coupon)
                .where(coupon.user.id.eq(userId))
                .fetch();

        return queryResults;
    }
}