package app.orbit.api.user.partner.domain.promotion.service.logic;

import app.orbit.api.user.partner.domain.promotion.payload.request.CouponPromotionCreateRequestDto;
import app.orbit.api.user.partner.domain.promotion.payload.response.CouponPromotionPathGetResponseDto;
import app.orbit.api.user.partner.domain.promotion.service.PromotionApiService;
import app.orbit.core.domain.promotion.db.entity.CouponPromotion;
import app.orbit.core.domain.promotion.db.factory.PromotionFactory;
import app.orbit.core.domain.promotion.service.CouponPromotionService;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.repository.UserQuery;
import app.orbit.core.global.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class PromotionApiServiceLogic implements PromotionApiService {
    private final UserQuery userQuery;
    private final PromotionFactory promotionFactory;
    private final CouponPromotionService couponPromotionService;

    @Override
    @Transactional
    public CouponPromotionPathGetResponseDto createCouponPromotion(CouponPromotionCreateRequestDto couponPromotionDto) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 쿠폰 프로모션을 생성한다.
        CouponPromotion couponPromotion = couponPromotionService.createCouponPromotion(promotionFactory.toCouponPromotion(user, couponPromotionDto.toCouponPromotionCreateDto()));

        return CouponPromotionPathGetResponseDto.create(couponPromotion);
    }
}