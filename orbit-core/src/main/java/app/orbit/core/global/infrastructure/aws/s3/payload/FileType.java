package app.orbit.core.global.infrastructure.aws.s3.payload;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum FileType {

    /**
     * JPG 파일
     */
    JPG("JPG", "jpg", "image/jpg"),

    /**
     * JPEG 파일
     */
    JPEG("JPEG", "jpeg", "image/jpeg"),

    /**
     * PNG 파일
     */
    PNG("PNG", "png", "image/png");

    private final String code;
    private final String content;
    private final String contentType;
}