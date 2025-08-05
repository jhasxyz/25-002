package app.orbit.core.domain.partner.db.entity;

import app.orbit.core.global.db.rds.meta.DomainEntityValue;
import app.orbit.core.global.db.rds.model.Phone;
import app.orbit.core.global.db.rds.model.Picture;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 파트너 프로필 클래스
 */
@Getter
@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PartnerProfile implements DomainEntityValue {

    /**
     * 파트너 프로필 이름 [대표 이름]
     */
    private String name;

    /**
     * 파트너 프로필 이메일 [대표 이메일]
     */
    private String email;

    /**
     * 파트너 프로필 전화번호 [대표 전화번호]
     */
    @Embedded
    private Phone phone;

    /**
     * 파트너 프로필 사진
     */
    @Embedded
    private Picture picture;

    /**
     * 파트너 프로필을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public PartnerProfile(String name, String email, String phoneNumber, String pictureImage) {
        this.name = name;
        this.email = email;
        this.phone = Phone.create(phoneNumber);
        this.picture = Picture.create(pictureImage);
    }

    /**
     * 파트너 프로필을 생성한다.
     */
    public static PartnerProfile create(String name, String email, String phoneNumber) {
        return PartnerProfile.builder()
                .name(name)
                .email(email)
                .phoneNumber(phoneNumber)
                .build();
    }

    /**
     * 파트너 프로필 생성 여부를 확인한다.
     */
    public Boolean isEntityCreated() {
        return this.name != null && this.email != null && this.phone != null && this.picture != null;
    }

    /**
     * 파트너 프로필을 수정한다.
     */
    public void update(PartnerProfile partnerProfile) {
        this.name = partnerProfile.getName();
        this.email = partnerProfile.getEmail();
        this.phone = partnerProfile.getPhone();
        this.picture = partnerProfile.getPicture();
    }
}