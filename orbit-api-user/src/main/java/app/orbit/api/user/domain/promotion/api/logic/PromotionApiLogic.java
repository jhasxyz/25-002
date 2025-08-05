package app.orbit.api.user.domain.promotion.api.logic;

import app.orbit.api.user.domain.promotion.api.PromotionApi;
import app.orbit.api.user.domain.promotion.payload.request.CouponCreateRequestDto;
import app.orbit.api.user.domain.promotion.payload.response.CouponListGetResponseDto;
import app.orbit.api.user.domain.promotion.payload.response.CouponPathGetResponseDto;
import app.orbit.api.user.domain.promotion.service.PromotionApiService;
import app.orbit.core.global.api.ServerResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = {"/api"})
public class PromotionApiLogic implements PromotionApi {
    private final PromotionApiService promotionApiService;

    @Override
    @PostMapping(value = {"/coupons"})
    public ResponseEntity<ServerResult<CouponPathGetResponseDto>> createCoupon(
        @RequestBody(required = true) CouponCreateRequestDto couponDto
    ) {
        ServerResult<CouponPathGetResponseDto> result = ServerResult.ok(promotionApiService.createCoupon(couponDto));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/coupons"})
    public ResponseEntity<ServerResult<CouponListGetResponseDto>> getCouponList(
        @RequestParam(required = true) Boolean isCouponExpired
    ) {
        ServerResult<CouponListGetResponseDto> result = ServerResult.ok(promotionApiService.getCouponList(isCouponExpired));

        return new ResponseEntity<>(result, result.status());
    }
}