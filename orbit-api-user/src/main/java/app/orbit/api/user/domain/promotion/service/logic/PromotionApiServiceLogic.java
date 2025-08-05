package app.orbit.api.user.domain.promotion.service.logic;

import app.orbit.api.user.domain.promotion.payload.request.CouponCreateRequestDto;
import app.orbit.api.user.domain.promotion.payload.response.CouponListGetResponseDto;
import app.orbit.api.user.domain.promotion.payload.response.CouponPathGetResponseDto;
import app.orbit.api.user.domain.promotion.service.PromotionApiService;
import app.orbit.core.domain.promotion.db.entity.Coupon;
import app.orbit.core.domain.promotion.db.entity.CouponPromotion;
import app.orbit.core.domain.promotion.db.factory.PromotionFactory;
import app.orbit.core.domain.promotion.service.CouponService;
import app.orbit.core.domain.promotion.db.repository.CouponPromotionQuery;
import app.orbit.core.domain.promotion.db.repository.CouponQuery;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.repository.UserQuery;
import app.orbit.core.global.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PromotionApiServiceLogic implements PromotionApiService {
    private final UserQuery userQuery;
    private final CouponQuery couponQuery;
    private final CouponPromotionQuery couponPromotionQuery;
    private final CouponService couponService;
    private final PromotionFactory promotionFactory;

    @Override
    @Transactional
    public CouponPathGetResponseDto createCoupon(CouponCreateRequestDto couponDto) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 쿠폰 프로모션을 조회한다.
        CouponPromotion couponPromotion = couponPromotionQuery.queryGetCouponPromotionByCouponPromotionNumber(couponDto.promotionNumber());
        // 쿠폰을 발급한다.
        Coupon coupon = couponService.createCoupon(couponPromotion, promotionFactory.toCoupon(user, couponPromotion));

        return CouponPathGetResponseDto.create(coupon);
    }

    @Override
    @Transactional(readOnly = true)
    public CouponListGetResponseDto getCouponList(Boolean isCouponExpired) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        List<Coupon> coupons = couponQuery.queryGetCouponsByUserId(user.getId());
        // 사용 가능한 쿠폰 목록을 조회한다. (사용 이전, 유효 기간 이전)
        List<Coupon> usableCoupons = this.filterUsableCoupons(coupons);

        // 만료된 쿠폰 조회 (사용 완료, 유효 기간 만료)
        if (isCouponExpired) {
            List<Coupon> unusableCoupons = this.filterUnusableCoupons(coupons);

            return CouponListGetResponseDto.create(usableCoupons, unusableCoupons);
        }

        return CouponListGetResponseDto.create(usableCoupons, new ArrayList<>());
    }

    private List<Coupon> filterUsableCoupons(List<Coupon> coupons) {
        return coupons.stream()
                .filter(coupon -> coupon.getStateType().isUseN() && coupon.isUsable())
                .toList();
    }

    private List<Coupon> filterUnusableCoupons(List<Coupon> coupons) {
        return coupons.stream()
                .filter(coupon -> coupon.getStateType().isUseY() || !coupon.isUsable())
                .toList();
    }
}