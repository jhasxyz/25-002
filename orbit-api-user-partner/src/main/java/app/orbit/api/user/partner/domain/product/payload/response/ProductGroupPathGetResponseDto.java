package app.orbit.api.user.partner.domain.product.payload.response;

import app.orbit.core.domain.product.db.entity.OptionGroup;
import app.orbit.core.domain.product.db.entity.Product;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;

/**
 * 상품 그룹 경로 조회 응답
 * @param id 상품 그룹 ID
 */
public record ProductGroupPathGetResponseDto(
    Long id
) implements ServerResponsePayload, Serializable {

    /**
     * 상품 그룹 경로 조회 응답을 생성한다.
     */
    public static ProductGroupPathGetResponseDto create(Product product) {
        return new ProductGroupPathGetResponseDto(
                product.getProductGroup().getId()
        );
    }

    /**
     * 상품 그룹 경로 조회 응답을 생성한다.
     */
    public static ProductGroupPathGetResponseDto create(ProductGroup productGroup) {
        return new ProductGroupPathGetResponseDto(
                productGroup.getId()
        );
    }

    /**
     * 상품 그룹 경로 조회 응답을 생성한다.
     */
    public static ProductGroupPathGetResponseDto create(OptionGroup optionGroup) {
        return new ProductGroupPathGetResponseDto(
                optionGroup.getProductGroup().getId()
        );
    }
}