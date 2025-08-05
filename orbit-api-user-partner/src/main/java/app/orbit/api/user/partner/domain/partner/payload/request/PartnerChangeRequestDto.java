package app.orbit.api.user.partner.domain.partner.payload.request;

import app.orbit.core.domain.partner.db.entity.PartnerProfile;
import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;

/**
 * 파트너 수정 요청
 * @param profileEmail 파트너 프로필 이메일
 * @param profilePhoneNumber 파트너 프로필 전화 번호
 * @param profilePictureImage 파트너 프로필 사진 이미지
 */
public record PartnerChangeRequestDto(
    String profileEmail,
    String profilePhoneNumber,
    String profilePictureImage
) implements ServerRequestPayload, Serializable {

    /**
     * 파트너 프로필을 생성한다.
     */
    public PartnerProfile toPartnerProfile() {
        return PartnerProfile.create(this.profileEmail, this.profilePhoneNumber, this.profilePhoneNumber);
    }
}