package app.orbit.api.user.domain.promotion.payload.response;

import app.orbit.core.domain.promotion.db.entity.Coupon;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;

/**
 * 쿠폰 경로 조회 응답
 * @param id 쿠폰 ID
 */
public record CouponPathGetResponseDto(
    Long id
) implements ServerResponsePayload, Serializable {

    /**
     * 쿠폰 경로 조회 응답을 생성한다.
     */
    public static CouponPathGetResponseDto create(Coupon coupon) {
        return new CouponPathGetResponseDto(
                coupon.getId()
        );
    }
}