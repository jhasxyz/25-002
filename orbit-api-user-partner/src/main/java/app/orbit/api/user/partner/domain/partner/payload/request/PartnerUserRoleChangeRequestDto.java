package app.orbit.api.user.partner.domain.partner.payload.request;

import app.orbit.core.domain.partner.db.entity.type.PartnerUserRoleType;
import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;

/**
 * 파트너 회원 권한 수정 요청
 * @param userId 회원 ID
 * @param roleType 파트너 회원 권한 유형
 */
public record PartnerUserRoleChangeRequestDto(
    Long userId,
    PartnerUserRoleType roleType
) implements ServerRequestPayload, Serializable {
    // ...
}