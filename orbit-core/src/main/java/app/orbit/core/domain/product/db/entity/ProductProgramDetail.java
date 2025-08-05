package app.orbit.core.domain.product.db.entity;

import app.orbit.core.global.db.rds.meta.DomainEntityValue;
import app.orbit.core.global.db.rds.model.Picture;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 상품 프로그램 상세 클래스
 */
@Getter
@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ProductProgramDetail implements DomainEntityValue {

    /**
     * 상품 프로그램 상세 내용
     */
    private String post;

    /**
     * 상품 프로그램 상세 포스터
     */
    @Embedded
    private Picture poster;

    /**
     * 상품 프로그램 상세를 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public ProductProgramDetail(String post, String posterImage) {
        this.post = post;
        this.poster = Picture.create(posterImage);
    }

    /**
     * 상품 프로그램 상세를 생성한다.
     */
    public static ProductProgramDetail create(String post, String posterImage) {
        return ProductProgramDetail.builder()
                .post(post)
                .posterImage(posterImage)
                .build();
    }

    /**
     * 상품 프로그램 상세 생성 여부를 확인한다.
     */
    public Boolean isEntityCreated() {
        return this.post != null && this.poster != null;
    }
}