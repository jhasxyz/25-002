package app.orbit.api.user.domain.product.service;

import app.orbit.api.user.domain.product.payload.response.OptionGroupListGetResponseDto;
import app.orbit.api.user.domain.product.payload.response.ProductGroupGetResponseDto;
import app.orbit.api.user.domain.product.payload.response.ProductGroupListGetResponseDto;
import app.orbit.api.user.domain.product.payload.response.ProductListGetResponseDto;
import app.orbit.core.global.dto.page.PageSliceResult;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface ProductApiService {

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
        String productSearch,
        Pageable pageable
    );

    /**
     * 상품 목록을 조회한다.
     */
    List<ProductListGetResponseDto> getProductList(
        Long productGroupId
    );

    /**
     * 옵션 목록을 조회한다.
     */
    List<OptionGroupListGetResponseDto> getOptionList(
        Long productGroupId,
        Long productId
    );
}