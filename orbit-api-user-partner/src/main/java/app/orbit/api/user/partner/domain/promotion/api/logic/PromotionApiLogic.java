package app.orbit.api.user.partner.domain.promotion.api.logic;

import app.orbit.api.user.partner.domain.promotion.api.PromotionApi;
import app.orbit.api.user.partner.domain.promotion.payload.request.CouponPromotionCreateRequestDto;
import app.orbit.api.user.partner.domain.promotion.payload.response.CouponPromotionPathGetResponseDto;
import app.orbit.api.user.partner.domain.promotion.service.PromotionApiService;
import app.orbit.core.global.api.ServerResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = {"/api"})
public class PromotionApiLogic implements PromotionApi {
    private final PromotionApiService promotionApiService;

    @Override
    @PostMapping(value = {"/coupon-promotions"})
    public ResponseEntity<ServerResult<CouponPromotionPathGetResponseDto>> createCouponPromotion(
        @RequestBody(required = true) CouponPromotionCreateRequestDto couponPromotionDto
    ) {
        ServerResult<CouponPromotionPathGetResponseDto> result = ServerResult.ok(promotionApiService.createCouponPromotion(couponPromotionDto));

        return new ResponseEntity<>(result, result.status());
    }
}