package app.orbit.api.user.partner.domain.product.payload.request;

import app.orbit.core.domain.product.db.factory.payload.ProductProgramDetailChangeDto;
import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;

/**
 * 상품 프로그램 상세 수정 요청
 * @param post 상품 프로그램 상세 내용
 * @param posterImage 상품 프로그램 상세 포스터 이미지
 */
public record ProductProgramDetailChangeRequestDto(
    String post,
    String posterImage
) implements ServerRequestPayload, Serializable {

    public ProductProgramDetailChangeDto toProductProgramDetailChangeDto() {
        return new ProductProgramDetailChangeDto(this.post, this.posterImage);
    }
}