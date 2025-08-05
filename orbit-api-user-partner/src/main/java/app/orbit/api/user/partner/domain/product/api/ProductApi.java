package app.orbit.api.user.partner.domain.product.api;

import app.orbit.api.user.partner.domain.product.payload.request.*;
import app.orbit.api.user.partner.domain.product.payload.response.*;
import app.orbit.core.global.api.ServerResult;
import app.orbit.core.global.dto.page.PageSliceResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import java.util.List;

@Tag(name = "Product", description = "상품 APIs")
@SecurityRequirement(name = "access-token")
public interface ProductApi {

    /**
     * 상품 그룹을 생성한다.
     */
    @Operation(summary = "상품 그룹 생성", description = "")
    ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> createProductGroup(
        ProductGroupCreateRequestDto productGroupDto
    );

    /**
     * 상품을 생성한다.
     */
    @Operation(summary = "상품 생성", description = "")
    ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> createProduct(
        Long productGroupId,
        ProductCreateRequestDto productDto
    );

    /**
     * 옵션 그룹을 생성한다.
     */
    @Operation(summary = "옵션 그룹 생성", description = "")
    ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> createOptionGroup(
        Long productGroupId,
        OptionGroupCreateRequestDto optionGroupDto
    );

    /**
     * 상품 그룹을 조회한다.
     */
    @Operation(summary = "상품 그룹 조회", description = "")
    ResponseEntity<ServerResult<ProductGroupGetResponseDto>> getProductGroup(
        Long productGroupId
    );

    /**
     * 상품 그룹 목록을 조회한다.
     */
    @Operation(summary = "상품 그룹 목록 조회", description = "")
    ResponseEntity<ServerResult<PageSliceResult<ProductGroupListGetResponseDto>>> getProductGroupList(
        Integer page,
        Integer pageSize
    );

    /**
     * 상품 옵션 그룹 목록을 조회한다.
     */
    @Operation(summary = "상품 옵션 그룹 목록 조회", description = "")
    ResponseEntity<ServerResult<List<ProductOptionGroupListGetResponseDto>>> getProductOptionGroupList(
        Long productGroupId
    );

    /**
     * 상품 옵션 그룹 적용 목록을 조회한다.
     */
    @Operation(summary = "상품 옵션 그룹 적용 목록 조회", description = "")
    ResponseEntity<ServerResult<List<ProductOptionGroupApplicationListGetResponseDto>>> getProductOptionGroupApplicationList(
        Long productGroupId
    );

    /**
     * 상품 그룹 상태를 수정한다.
     */
    @Operation(summary = "상품 그룹 상태 수정", description = "")
    ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> changeProductGroupState(
        Long productGroupId,
        ProductGroupStateChangeRequestDto productGroupStateDto
    );

    /**
     * 상품 그룹 프로그램을 수정한다.
     */
    @Operation(summary = "상품 그룹 프로그램 수정", description = "")
    ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> changeProductGroupProgram(
        Long productGroupId,
        ProductProgramChangeRequestDto productProgramDto
    );

    /**
     * 상품 그룹 프로그램 상세를 수정한다.
     */
    @Operation(summary = "상품 그룹 프로그램 상세 수정", description = "")
    ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> changeProductGroupProgramDetail(
        Long productGroupId,
        ProductProgramDetailChangeRequestDto productProgramDetailDto
    );

    /**
     * 상품에 옵션 그룹을 적용한다.
     */
    @Operation(summary = "상품 옵션 그룹 적용", description = "")
    ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> applyProductOptionGroup(
        Long productGroupId,
        Long productId,
        ProductOptionGroupChangeRequestDto productOptionDto
    );

    /**
     * 상품에 옵션 그룹을 적용 취소한다.
     */
    @Operation(summary = "상품 옵션 그룹 적용 취소", description = "")
    ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> applyCancelProductOptionGroup(
        Long productGroupId,
        Long productId,
        ProductOptionGroupChangeRequestDto productOptionDto
    );

    /**
     * 상품 그룹을 삭제한다.
     */
    @Operation(summary = "상품 그룹 삭제", description = "")
    ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> deleteProductGroup(
        Long productGroupId
    );

    /**
     * 상품을 삭제한다.
     */
    @Operation(summary = "상품 삭제", description = "")
    ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> deleteProduct(
        Long productGroupId,
        Long productId
    );

    /**
     * 옵션 그룹을 삭제한다.
     */
    @Operation(summary = "옵션 그룹 삭제", description = "")
    ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> deleteOptionGroup(
        Long productGroupId,
        Long optionGroupId
    );
}