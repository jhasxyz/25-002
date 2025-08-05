package app.orbit.api.user.partner.domain.user.payload.response;

import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.global.db.rds.model.Picture;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 회원 조회 응답
 * @param id 회원 ID
 * @param name 회원 이름
 * @param profileName 회원 프로필 이름
 * @param profileEmail 회원 프로필 이메일
 * @param profilePhoneNumber 회원 프로필 전화 번호
 * @param profilePictureImage 회원 프로필 사진 이미지
 * @param createDateTime 회원 생성 시점
 */
public record UserGetResponseDto(
    Long id,
    String name,
    String profileName,
    String profileEmail,
    String profilePhoneNumber,
    String profilePictureImage,
    LocalDateTime createDateTime
) implements ServerResponsePayload, Serializable {

    /**
     * 회원 조회 응답을 생성한다.
     */
    public static UserGetResponseDto create(User user) {
        return new UserGetResponseDto(
                user.getId(),
                user.getName(),
                user.getProfile().getName(),
                user.getProfile().getEmail(),
                user.getProfile().getPhone().getNumber(),
                Picture.getImage(user.getProfile().getPicture()),
                user.getCreateDateTime()
        );
    }
}