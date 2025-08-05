package app.orbit.api.user.partner.domain.product.payload.response;

import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;

/**
 * 상품 그룹 체크리스트 조회 응답
 * @param id 상품 그룹 ID
 * @param partnerId 파트너 ID
 * @param programName 상품 프로그램 이름
 * @param hasPlace 상품 장소 등록 여부
 * @param hasProgram 상품 프로그램 등록 여부
 * @param hasProgramDetail 상품 프로그램 상세 등록 여부
 * @param hasProduct 상품 등록 여부
 */
public record ProductGroupCheckListGetResponseDto(
    Long id,
    Long partnerId,
    String programName,
    Boolean hasPlace,
    Boolean hasProgram,
    Boolean hasProgramDetail,
    Boolean hasProduct
) implements ServerResponsePayload, Serializable {

    /**
     * 상품 그룹 체크리스트 조회 응답을 생성한다.
     */
    public static ProductGroupCheckListGetResponseDto create(ProductGroup productGroup, Boolean hasProduct) {
        return new ProductGroupCheckListGetResponseDto(
                productGroup.getId(),
                productGroup.getPartner().getId(),
                productGroup.getProductProgram().getName(),
                productGroup.hasProductPlace(),
                productGroup.hasProductProgram(),
                productGroup.hasProductProgramDetail(),
                hasProduct
        );
    }
}