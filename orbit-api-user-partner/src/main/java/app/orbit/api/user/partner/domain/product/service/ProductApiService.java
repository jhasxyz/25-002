package app.orbit.api.user.partner.domain.product.service;

import app.orbit.api.user.partner.domain.product.payload.request.*;
import app.orbit.api.user.partner.domain.product.payload.response.*;
import app.orbit.core.global.dto.page.PageSliceResult;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface ProductApiService {

    /**
     * 상품 그룹을 생성한다.
     */
    ProductGroupPathGetResponseDto createProductGroup(
        ProductGroupCreateRequestDto productGroupDto
    );

    /**
     * 상품을 생성한다.
     */
    ProductGroupPathGetResponseDto createProduct(
        Long productGroupId,
        ProductCreateRequestDto productDto
    );

    /**
     * 옵션 그룹을 생성한다.
     */
    ProductGroupPathGetResponseDto createOptionGroup(
        Long productGroupId,
        OptionGroupCreateRequestDto optionGroupDto
    );

    /**
     * 상품 그룹 체크 리스트를 조회한다.
     */
    ProductGroupCheckListGetResponseDto getProductGroupCheckList(
        Long productGroupId
    );

    /**
     * 상품 그룹을 조회한다.
     */
    ProductGroupGetResponseDto getProductGroup(
        Long productGroupId
    );

    /**
     * 상품 그룹 목록을 조회한다.
     */
    PageSliceResult<ProductGroupListGetResponseDto> getProductGroupList(
        Pageable pageable
    );

    /**
     * 상품 옵션 그룹 목록을 조회한다.
     */
    List<ProductOptionGroupListGetResponseDto> getProductOptionGroupList(
        Long productGroupId
    );

    /**
     * 상품 옵션 그룹 적용 목록을 조회한다.
     */
    List<ProductOptionGroupApplicationListGetResponseDto> getProductOptionGroupApplicationList(
        Long productGroupId
    );

    /**
     * 상품 그룹 상태를 수정한다.
     */
    ProductGroupPathGetResponseDto changeProductGroupState(
        Long productGroupId,
        ProductGroupStateChangeRequestDto productGroupStateDto);

    /**
     * 상품 그룹 프로그램을 수정한다.
     */
    ProductGroupPathGetResponseDto changeProductProgram(
        Long productGroupId,
        ProductProgramChangeRequestDto productProgramDto
    );

    /**
     * 상품 그룹 프로그램 상세를 수정한다.
     */
    ProductGroupPathGetResponseDto changeProductProgramDetail(
        Long productGroupId,
        ProductProgramDetailChangeRequestDto productProgramDetailDto
    );

    /**
     * 상품 옵션 그룹을 적용한다.
     */
    ProductGroupPathGetResponseDto applyProductOptionGroup(
        Long productGroupId,
        Long productId,
        ProductOptionGroupChangeRequestDto productOptionGroupDto
    );

    /**
     * 상품 옵션 그룹을 적용 취소한다.
     */
    ProductGroupPathGetResponseDto applyCancelProductOptionGroup(
        Long productGroupId,
        Long productId,
        ProductOptionGroupChangeRequestDto productOptionGroupDto
    );

    /**
     * 상품 그룹을 삭제한다.
     */
    ProductGroupPathGetResponseDto deleteProductGroup(
        Long productGroupId
    );

    /**
     * 상품을 삭제한다.
     */
    ProductGroupPathGetResponseDto deleteProduct(
        Long productGroupId,
        Long productId
    );

    /**
     * 옵션 그룹을 삭제한다.
     */
    ProductGroupPathGetResponseDto deleteOptionGroup(
        Long productGroupId,
        Long optionGroupId
    );
}