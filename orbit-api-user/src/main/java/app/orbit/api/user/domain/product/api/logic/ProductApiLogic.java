package app.orbit.api.user.domain.product.api.logic;

import app.orbit.api.user.domain.product.api.ProductApi;
import app.orbit.api.user.domain.product.payload.response.OptionGroupListGetResponseDto;
import app.orbit.api.user.domain.product.payload.response.ProductGroupGetResponseDto;
import app.orbit.api.user.domain.product.payload.response.ProductGroupListGetResponseDto;
import app.orbit.api.user.domain.product.payload.response.ProductListGetResponseDto;
import app.orbit.api.user.domain.product.service.ProductApiService;
import app.orbit.core.global.api.ServerResult;
import app.orbit.core.global.dto.page.PageSliceResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = {"/api"})
public class ProductApiLogic implements ProductApi {
    private final ProductApiService productApiService;

    @Override
    @GetMapping(value = {"/product-groups/{productGroupId}"})
    public ResponseEntity<ServerResult<ProductGroupGetResponseDto>> getProductGroup(
        @PathVariable(required = true) Long productGroupId
    ) {
        ServerResult<ProductGroupGetResponseDto> result = ServerResult.ok(productApiService.getProductGroup(productGroupId));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/product-groups"})
    public ResponseEntity<ServerResult<PageSliceResult<ProductGroupListGetResponseDto>>> getProductGroupList(
        @RequestParam(required = false) String productSearch,
        @RequestParam(required = true) Integer page,
        @RequestParam(required = true) Integer pageSize
    ) {
        ServerResult<PageSliceResult<ProductGroupListGetResponseDto>> result = ServerResult.ok(productApiService.getProductGroupList(productSearch, PageRequest.of(page, pageSize)));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/product-groups/{productGroupId}/products"})
    public ResponseEntity<ServerResult<List<ProductListGetResponseDto>>> getProductList(
        @PathVariable(required = true) Long productGroupId
    ) {
        ServerResult<List<ProductListGetResponseDto>> result = ServerResult.ok(productApiService.getProductList(productGroupId));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/product-groups/{productGroupId}/products/{productId}/options"})
    public ResponseEntity<ServerResult<List<OptionGroupListGetResponseDto>>> getOptionList(
        @PathVariable(required = true) Long productGroupId,
        @PathVariable(required = true) Long productId
    ) {
        ServerResult<List<OptionGroupListGetResponseDto>> result = ServerResult.ok(productApiService.getOptionList(productGroupId, productId));

        return new ResponseEntity<>(result, result.status());
    }
}