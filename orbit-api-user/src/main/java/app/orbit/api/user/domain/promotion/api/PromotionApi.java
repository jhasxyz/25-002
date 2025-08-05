package app.orbit.api.user.domain.promotion.api;

import app.orbit.api.user.domain.promotion.payload.request.CouponCreateRequestDto;
import app.orbit.api.user.domain.promotion.payload.response.CouponListGetResponseDto;
import app.orbit.api.user.domain.promotion.payload.response.CouponPathGetResponseDto;
import app.orbit.core.global.api.ServerResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Promotion", description = "프로모션 APIs")
@SecurityRequirement(name = "access-token")
public interface PromotionApi {

    /**
     * 쿠폰을 생성한다.
     */
    @Operation(summary = "쿠폰 생성", description = "")
    ResponseEntity<ServerResult<CouponPathGetResponseDto>> createCoupon(
        CouponCreateRequestDto couponDto
    );

    /**
     * 쿠폰 목록을 조회한다.
     */
    @Operation(summary = "쿠폰 목록 조회", description = "")
    ResponseEntity<ServerResult<CouponListGetResponseDto>> getCouponList(
        Boolean isCouponExpired
    );
}