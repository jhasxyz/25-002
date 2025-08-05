package app.orbit.api.user.domain.product.api;

import app.orbit.api.user.domain.product.payload.response.OptionGroupListGetResponseDto;
import app.orbit.api.user.domain.product.payload.response.ProductGroupGetResponseDto;
import app.orbit.api.user.domain.product.payload.response.ProductGroupListGetResponseDto;
import app.orbit.api.user.domain.product.payload.response.ProductListGetResponseDto;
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
        String productSearch,
        Integer page,
        Integer pageSize
    );

    /**
     * 상품 목록을 조회한다.
     */
    @Operation(summary = "상품 목록 조회", description = "")
    ResponseEntity<ServerResult<List<ProductListGetResponseDto>>> getProductList(
        Long productGroupId
    );

    /**
     * 옵션 목록을 조회한다.
     */
    @Operation(summary = "옵션 목록 조회", description = "")
    ResponseEntity<ServerResult<List<OptionGroupListGetResponseDto>>> getOptionList(
        Long productGroupId,
        Long productId
    );
}