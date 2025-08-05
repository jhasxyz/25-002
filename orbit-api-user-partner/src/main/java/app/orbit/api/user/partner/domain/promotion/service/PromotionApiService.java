package app.orbit.api.user.partner.domain.promotion.service;

import app.orbit.api.user.partner.domain.promotion.payload.request.CouponPromotionCreateRequestDto;
import app.orbit.api.user.partner.domain.promotion.payload.response.CouponPromotionPathGetResponseDto;

public interface PromotionApiService {

    /**
     * 쿠폰 프로모션을 생성한다.
     */
    CouponPromotionPathGetResponseDto createCouponPromotion(
        CouponPromotionCreateRequestDto couponPromotionDto
    );
}