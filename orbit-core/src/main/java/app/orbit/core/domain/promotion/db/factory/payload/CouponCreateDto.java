package app.orbit.core.domain.promotion.db.factory.payload;

import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;

/**
 * 쿠폰 생성 클래스
 * @param promotionNumber 쿠폰 프로모션 번호
 */
public record CouponCreateDto(
    String promotionNumber
) implements ServerPayload, Serializable {
    // ...
}