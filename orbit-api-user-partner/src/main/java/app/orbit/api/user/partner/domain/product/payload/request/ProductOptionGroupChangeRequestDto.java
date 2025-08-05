package app.orbit.api.user.partner.domain.product.payload.request;

import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;

/**
 * 상품 옵션 그룹 수정 요청
 * @param optionGroupId 옵션 그룹 ID
 */
public record ProductOptionGroupChangeRequestDto(
    Long optionGroupId
) implements ServerRequestPayload, Serializable {
    // ...
}