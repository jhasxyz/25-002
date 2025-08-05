package app.orbit.api.user.domain.promotion.payload.request;

import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;

/**
 * 쿠폰 생성 요청
 * @param promotionNumber 쿠폰 프로모션 번호
 */
public record CouponCreateRequestDto(
    String promotionNumber
) implements ServerRequestPayload, Serializable {
    // ...
}