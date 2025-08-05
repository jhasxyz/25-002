package app.orbit.api.user.domain.promotion.service;

import app.orbit.api.user.domain.promotion.payload.request.CouponCreateRequestDto;
import app.orbit.api.user.domain.promotion.payload.response.CouponListGetResponseDto;
import app.orbit.api.user.domain.promotion.payload.response.CouponPathGetResponseDto;

public interface PromotionApiService {

    /**
     * 쿠폰을 생성한다.
     */
    CouponPathGetResponseDto createCoupon(
        CouponCreateRequestDto couponDto
    );

    /**
     * 쿠폰 목록을 조회한다.
     * - 쿠폰 만료 여부 값으로 만료된 쿠폰과 만료되지 않은 쿠폰을 조회한다.
     */
    CouponListGetResponseDto getCouponList(
        Boolean isCouponExpired
    );
}