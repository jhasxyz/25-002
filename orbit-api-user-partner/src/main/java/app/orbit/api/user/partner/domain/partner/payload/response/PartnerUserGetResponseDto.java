package app.orbit.api.user.partner.domain.partner.payload.response;

import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.entity.UserProfile;
import app.orbit.core.global.db.rds.model.Picture;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;

/**
 * 파트너 회원 조회 응답
 * @param userId
 * @param userProfileName
 * @param userProfileEmail
 * @param userProfilePictureImage
 */
public record PartnerUserGetResponseDto(
    Long userId,
    String userProfileName,
    String userProfileEmail,
    String userProfilePictureImage
) implements ServerResponsePayload, Serializable {

    /**
     * 파트너 회원 조회 응답을 생성한다.
     */
    public static PartnerUserGetResponseDto create(User user) {
        UserProfile userProfile = user.getProfile();

        return new PartnerUserGetResponseDto(
                user.getId(),
                userProfile.getName(),
                userProfile.getEmail(),
                Picture.getImage(userProfile.getPicture())
        );
    }
}