package app.orbit.api.user.partner.domain.partner.payload.request;

import app.orbit.core.domain.partner.db.entity.type.PartnerUserStateType;
import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;

/**
 * 파트너 회원 상태 수정 요청
 * @param stateType 파트너 회원 상태 유형
 */
public record PartnerUserStateChangeRequestDto(
    PartnerUserStateType stateType
) implements ServerRequestPayload, Serializable {
    // ...
}