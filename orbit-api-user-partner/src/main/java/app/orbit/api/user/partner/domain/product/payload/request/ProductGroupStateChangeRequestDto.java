package app.orbit.api.user.partner.domain.product.payload.request;

import app.orbit.core.domain.product.db.entity.type.ProductGroupStateType;
import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;

/**
 * 상품 그룹 상태 수정 요청
 * @param stateType 상품 그룹 상태 유형
 */
public record ProductGroupStateChangeRequestDto(
    ProductGroupStateType stateType
) implements ServerRequestPayload, Serializable {
    // ...
}