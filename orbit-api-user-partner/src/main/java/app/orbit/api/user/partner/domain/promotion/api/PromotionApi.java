package app.orbit.api.user.partner.domain.promotion.api;

import app.orbit.api.user.partner.domain.promotion.payload.request.CouponPromotionCreateRequestDto;
import app.orbit.api.user.partner.domain.promotion.payload.response.CouponPromotionPathGetResponseDto;
import app.orbit.core.global.api.ServerResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Promotion", description = "프로모션 APIs")
@SecurityRequirement(name = "access-token")
public interface PromotionApi {

    /**
     * 쿠폰 프로모션을 생성한다.
     */
    @Operation(summary = "쿠폰 프로모션 생성", description = "")
    ResponseEntity<ServerResult<CouponPromotionPathGetResponseDto>> createCouponPromotion(
        CouponPromotionCreateRequestDto couponPromotionDto
    );
}