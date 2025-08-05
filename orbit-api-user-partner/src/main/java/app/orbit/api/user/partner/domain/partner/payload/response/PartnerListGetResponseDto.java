package app.orbit.api.user.partner.domain.partner.payload.response;

import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.partner.db.entity.PartnerUser;
import app.orbit.core.domain.partner.db.entity.type.PartnerUserRoleType;
import app.orbit.core.domain.partner.db.entity.type.PartnerUserStateType;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.global.db.rds.model.Picture;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;

/**
 * 파트너 목록 조회 응답
 * @param id 파트너 ID
 * @param name 파트너 프로필 이름
 * @param pictureImage 파트너 프로필 이미지
 * @param roleType 파트너 회원 권한 유형
 * @param stateType 파트너 회원 상태 유형
 */
public record PartnerListGetResponseDto(
    Long id,
    String name,
    String pictureImage,
    PartnerUserRoleType roleType,
    PartnerUserStateType stateType
) implements ServerResponsePayload, Serializable {

    /**
     * 파트너 목록 조회 응답을 생성한다.
     */
    public static PartnerListGetResponseDto create(User user, Partner partner) {
        PartnerUser partnerUser = partner.getPartnerUserMember(user.getId());

        return new PartnerListGetResponseDto(
                partner.getId(),
                partner.getProfile().getName(),
                Picture.getImage(partner.getProfile().getPicture()),
                partnerUser.getRoleType(),
                partnerUser.getStateType()
        );
    }

    /**
     * 파트너 목록 조회 응답을 생성한다.
     */
    public static PartnerListGetResponseDto create(PartnerUser partnerUser) {
        return new PartnerListGetResponseDto(
                partnerUser.getPartner().getId(),
                partnerUser.getPartner().getProfile().getName(),
                Picture.getImage(partnerUser.getPartner().getProfile().getPicture()),
                partnerUser.getRoleType(),
                partnerUser.getStateType()
        );
    }
}