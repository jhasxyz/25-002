package app.orbit.core.global.infrastructure.aws.ses.payload.domain;

import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 상품 그룹 만료 메일
 * @param productGroupCount 상품 그룹 개수
 * @param productGroups 상품 그룹 목록
 * @param expireDateTime 만료 시점
 */
public record ProductGroupExpireMailDto(
    Integer productGroupCount,
    List<ProductGroupDto> productGroups,
    LocalDateTime expireDateTime
) implements ServerPayload, Serializable {

    /**
     * 상품 그룹 만료 상태 수정 메일을 생성한다.
     */
    public static ProductGroupExpireMailDto create(List<ProductGroup> productGroups, LocalDateTime expireDateTime) {
        return new ProductGroupExpireMailDto(
                productGroups.size(),
                ProductGroupDto.createAll(productGroups),
                expireDateTime
        );
    }

    /**
     * 상품 그룹
     * @param id 상품 그룹 ID
     * @param programName 상품 프로그램 이름
     */
    public record ProductGroupDto(
        Long id,
        String programName
    ) implements ServerPayload, Serializable {

        /**
         * 상품 그룹을 생성한다.
         */
        public static ProductGroupDto create(ProductGroup productGroup) {
            return new ProductGroupDto(
                    productGroup.getId(),
                    productGroup.getProductProgram().getName()
            );
        }

        /**
         * 상품 그룹 목록을 생성한다.
         */
        public static List<ProductGroupDto> createAll(List<ProductGroup> productGroups) {
            return productGroups.stream().map(ProductGroupDto::create).toList();
        }
    }
}