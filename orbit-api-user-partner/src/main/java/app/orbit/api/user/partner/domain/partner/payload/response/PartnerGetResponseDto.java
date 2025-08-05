package app.orbit.api.user.partner.domain.partner.payload.response;

import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.partner.db.entity.PartnerProfile;
import app.orbit.core.domain.partner.db.entity.PartnerUser;
import app.orbit.core.domain.partner.db.entity.type.PartnerUserRoleType;
import app.orbit.core.domain.partner.db.entity.type.PartnerUserStateType;
import app.orbit.core.global.db.rds.model.Picture;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;
import java.util.List;

/**
 * 파트너 조회 응답
 * @param partner 파트너
 * @param partnerUserMaster 파트너 회원 마스터
 * @param partnerUserMembers 파트너 회원 멤버 목록
 */
public record PartnerGetResponseDto(
    PartnerDto partner,
    PartnerUserDto partnerUserMaster,
    List<PartnerUserDto> partnerUserMembers
) implements ServerResponsePayload, Serializable {

    /**
     * 파트너 조회 응답을 생성한다.
     */
    public static PartnerGetResponseDto create(Partner partner) {
        return new PartnerGetResponseDto(
                PartnerDto.create(partner),
                PartnerUserDto.create(partner.getPartnerUserMaster()),
                PartnerUserDto.createAll(partner.getPartnerUsers())
        );
    }
    
    /**
     * 파트너
     * @param id 파트너 ID
     * @param profileName 파트너 프로필 이름
     * @param profileEmail 파트너 프로필 이메일
     * @param profilePhoneNumber 파트너 프로필 연락처 번호
     * @param profilePictureImage 파트너 프로필 사진 이미지
     */
    public record PartnerDto(
        Long id,
        String profileName,
        String profileEmail,
        String profilePhoneNumber,
        String profilePictureImage
    ) implements Serializable {

        public static PartnerDto create(Partner partner) {
            PartnerProfile partnerProfile = partner.getProfile();

            return new PartnerDto(
                    partner.getId(),
                    partnerProfile.getName(),
                    partnerProfile.getEmail(),
                    partnerProfile.getPhone().getNumber(),
                    Picture.getImage(partnerProfile.getPicture())
            );
        }
    }

    /**
     * 파트너 회원
     * @param userId 회원 ID
     * @param userProfileName 회원 프로필 이름
     * @param userProfileEmail 회원 프로필 이메일
     * @param userProfilePhoneNumber 회원 프로필 전화 번호
     * @param userProfilePictureImage 회원 프로필 사진 이미지
     * @param roleType 회원 권한 유형
     * @param stateType 회원 상태 유형
     */
    public record PartnerUserDto(
        Long userId,
        String userProfileName,
        String userProfileEmail,
        String userProfilePhoneNumber,
        String userProfilePictureImage,
        PartnerUserRoleType roleType,
        PartnerUserStateType stateType
    ) implements Serializable {

        public static PartnerUserDto create(PartnerUser partnerUser) {
            return new PartnerUserDto(
                    partnerUser.getUser().getId(),
                    partnerUser.getUser().getProfile().getName(),
                    partnerUser.getUser().getProfile().getEmail(),
                    partnerUser.getUser().getProfile().getPhone().getNumber(),
                    Picture.getImage(partnerUser.getUser().getProfile().getPicture()),
                    partnerUser.getRoleType(),
                    partnerUser.getStateType()
            );
        }

        public static List<PartnerUserDto> createAll(List<PartnerUser> partnerUsers) {
            return partnerUsers.stream().map(PartnerUserDto::create).toList();
        }
    }
}