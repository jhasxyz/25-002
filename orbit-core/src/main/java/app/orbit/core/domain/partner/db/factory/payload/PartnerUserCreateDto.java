package app.orbit.core.domain.partner.db.factory.payload;

import app.orbit.core.domain.partner.db.entity.type.PartnerUserRoleType;
import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;

/**
 * 파트너 회원 생성 클래스
 * @param roleType 파트너 회원 권한 유형
 */
public record PartnerUserCreateDto(
    PartnerUserRoleType roleType
) implements ServerPayload, Serializable {
    // ...
}