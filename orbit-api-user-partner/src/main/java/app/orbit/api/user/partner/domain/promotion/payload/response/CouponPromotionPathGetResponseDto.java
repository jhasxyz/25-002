package app.orbit.api.user.partner.domain.promotion.payload.response;

import app.orbit.core.domain.promotion.db.entity.CouponPromotion;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;

/**
 * 쿠폰 프로모션 경로 조회 응답
 * @param id 쿠폰 프로모션 ID
 */
public record CouponPromotionPathGetResponseDto(
    Long id
) implements ServerResponsePayload, Serializable {

    /**
     * 쿠폰 프로모션 경로 조회 응답을 생성한다.
     */
    public static CouponPromotionPathGetResponseDto create(CouponPromotion couponPromotion) {
        return new CouponPromotionPathGetResponseDto(
                couponPromotion.getId()
        );
    }
}