package app.orbit.api.user.partner.domain.partner.payload.request;

import app.orbit.core.domain.partner.db.entity.type.PartnerUserRoleType;
import app.orbit.core.domain.partner.db.factory.payload.PartnerUserCreateDto;
import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;

/**
 * 파트너 회원 생성 요청
 * @param userProfileEmail 회원 프로필 이메일
 * @param roleType 파트너 회원 권한 유형
 */
public record PartnerUserCreateRequestDto(
    String userProfileEmail,
    PartnerUserRoleType roleType
) implements ServerRequestPayload, Serializable {

    /**
     * 파트너 회원 생성을 생성한다.
     */
    public PartnerUserCreateDto toPartnerUserCreateDto() {
        return new PartnerUserCreateDto(this.roleType);
    }
}