package app.orbit.api.user.partner.domain.user.payload.request;

import app.orbit.core.domain.user.db.factory.payload.UserCreateDto;
import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;

/**
 * 회원 생성 요청
 * @param name 회원 이름
 * @param password 회원 비밀번호
 * @param profileName 회원 프로필 이름
 * @param profileEmail 회원 프로필 이메일
 * @param profilePhoneNumber 회원 프로필 전화 번호
 */
public record UserCreateRequestDto(
    String name,
    String password,
    String profileName,
    String profileEmail,
    String profilePhoneNumber
) implements ServerPayload, Serializable {

    public UserCreateDto toUserCreateDto() {
        return new UserCreateDto(this.name, this.password, this.profileName, this.profileEmail, this.profilePhoneNumber);
    }
}