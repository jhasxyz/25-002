package app.orbit.api.user.partner.domain.partner.payload.request;

import app.orbit.core.domain.partner.db.entity.type.PartnerUserRoleType;
import app.orbit.core.domain.partner.db.factory.payload.PartnerCreateDto;
import app.orbit.core.domain.partner.db.factory.payload.PartnerUserCreateDto;
import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;

/**
 * 파트너 생성 요청
 * @param profileName 파트너 프로필 이름
 * @param profileEmail 파트너 프로필 이메일
 * @param profilePhoneNumber 파트너 프로필 전화 번호
 */
public record PartnerCreateRequestDto(
    String profileName,
    String profileEmail,
    String profilePhoneNumber
) implements ServerRequestPayload, Serializable {

    /**
     * 파트너 생성을 생성한다.
     */
    public PartnerCreateDto toPartnerCreateDto() {
        return new PartnerCreateDto(this.profileName, this.profileEmail, this.profilePhoneNumber);
    }

    /**
     * 파트너 회원 생성을 생성한다.
     */
    public PartnerUserCreateDto toPartnerUserCreateDto() {
        return new PartnerUserCreateDto(PartnerUserRoleType.MASTER);
    }
}