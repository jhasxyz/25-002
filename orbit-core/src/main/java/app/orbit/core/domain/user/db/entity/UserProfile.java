package app.orbit.core.domain.user.db.entity;

import app.orbit.core.global.db.rds.meta.DomainEntityValue;
import app.orbit.core.global.db.rds.model.Phone;
import app.orbit.core.global.db.rds.model.Picture;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 회원 프로필 클래스
 */
@Getter
@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserProfile implements DomainEntityValue {

    /**
     * 회원 프로필 이름
     */
    private String name;

    /**
     * 회원 프로필 이메일
     */
    private String email;

    /**
     * 회원 프로필 전화
     */
    @Embedded
    private Phone phone;

    /**
     * 회원 프로필 사진
     */
    @Embedded
    private Picture picture;

    /**
     * 회원 프로필을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public UserProfile(String name, String email, String phoneNumber, String pictureImage) {
        this.name = name;
        this.email = email;
        this.phone = Phone.create(phoneNumber);
        this.picture = Picture.create(pictureImage);
    }

    /**
     * 회원 프로필을 생성한다.
     */
    public static UserProfile create(String name, String email, String phoneNumber) {
        return UserProfile.builder()
                .name(name)
                .email(email)
                .phoneNumber(phoneNumber)
                .build();
    }

    /**
     * 회원 프로필을 생성한다.
     */
    public static UserProfile create(String name, String email, String phoneNumber, String pictureImage) {
        return UserProfile.builder()
                .name(name)
                .email(email)
                .phoneNumber(phoneNumber)
                .pictureImage(pictureImage)
                .build();
    }
}