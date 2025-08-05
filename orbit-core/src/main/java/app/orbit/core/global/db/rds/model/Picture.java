package app.orbit.core.global.db.rds.model;

import app.orbit.core.global.db.rds.meta.DomainEntityValue;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 사진
 */
@Getter
@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Picture implements DomainEntityValue {

    /**
     * 사진 이미지
     */
    private String image;

    /**
     * 사진을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public Picture(String image) {
        this.image = image;
    }

    /**
     * 사진을 생성한다.
     */
    public static Picture create(String image) {
        return new Picture(image);
    }

    /**
     * 사진 이미지를 가져온다.
     */
    public static String getImage(Picture picture) {
        return picture != null ? picture.getImage() : null;
    }

    /**
     * 사진 생성 여부를 확인한다.
     */
    public Boolean isCreated() {
        return this.image != null;
    }
}