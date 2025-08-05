package app.orbit.core.domain.product.db.factory.payload;

import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;

/**
 * 상품 프로그램 상세 수정
 * @param post 상품 프로그램 상세 내용
 * @param posterImage 상품 프로그램 상세 포스터 이미지
 */
public record ProductProgramDetailChangeDto(
    String post,
    String posterImage
) implements ServerPayload, Serializable {
    // ...
}