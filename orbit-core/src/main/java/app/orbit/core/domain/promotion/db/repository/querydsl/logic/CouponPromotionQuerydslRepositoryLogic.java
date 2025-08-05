package app.orbit.core.domain.promotion.db.repository.querydsl.logic;

import app.orbit.core.domain.promotion.db.entity.CouponPromotion;
import app.orbit.core.domain.promotion.db.entity.QCouponPromotion;
import app.orbit.core.domain.promotion.db.repository.querydsl.CouponPromotionQuerydslRepository;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

/**
 * 쿠폰 프로모션 쿼리 클래스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@SuppressWarnings(value = {"ALL"})
public class CouponPromotionQuerydslRepositoryLogic implements CouponPromotionQuerydslRepository {
    private final JPAQueryFactory queryFactory;
    private final QCouponPromotion couponPromotion = QCouponPromotion.couponPromotion;

    @Override
    @Transactional(readOnly = true)
    public Boolean getCouponPromotionExistenceByCouponPromotionNumber(String couponPromotionNumber) {
        Integer queryResult = queryFactory.selectOne().from(couponPromotion)
                .where(couponPromotion.number.eq(couponPromotionNumber))
                .fetchFirst();

        return queryResult != null;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CouponPromotion> getCouponPromotionByCouponPromotionNumber(String couponPromotionNumber) {
        CouponPromotion queryResult = queryFactory.select(couponPromotion).from(couponPromotion)
                .where(couponPromotion.number.eq(couponPromotionNumber))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }
}