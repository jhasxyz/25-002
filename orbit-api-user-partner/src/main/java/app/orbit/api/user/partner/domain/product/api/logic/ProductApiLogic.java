package app.orbit.api.user.partner.domain.product.api.logic;

import app.orbit.api.user.partner.domain.product.api.ProductApi;
import app.orbit.api.user.partner.domain.product.payload.request.*;
import app.orbit.api.user.partner.domain.product.payload.response.*;
import app.orbit.api.user.partner.domain.product.service.ProductApiService;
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
    @PostMapping(value = {"/product-groups"})
    public ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> createProductGroup(
        @RequestBody(required = true) ProductGroupCreateRequestDto productGroupDto
    ) {
        ServerResult<ProductGroupPathGetResponseDto> result = ServerResult.ok(productApiService.createProductGroup(productGroupDto));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @PostMapping(value = {"/product-groups/{productGroupId}/products"})
//    @PostMapping(value = {"/products"})
    public ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> createProduct(
        @PathVariable(required = true) Long productGroupId,
        @RequestBody(required = true) ProductCreateRequestDto productDto
    ) {
        ServerResult<ProductGroupPathGetResponseDto> result = ServerResult.ok(productApiService.createProduct(productGroupId, productDto));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @PostMapping(value = {"/product-groups/{productGroupId}/options"})
//    @PostMapping(value = {"/option-groups"})
    public ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> createOptionGroup(
        @PathVariable(required = true) Long productGroupId,
        @RequestBody(required = true) OptionGroupCreateRequestDto optionGroupDto
    ) {
        ServerResult<ProductGroupPathGetResponseDto> result = ServerResult.ok(productApiService.createOptionGroup(productGroupId, optionGroupDto));

        return new ResponseEntity<>(result, result.status());
    }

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
        @RequestParam(required = true) Integer page,
        @RequestParam(required = true) Integer pageSize
    ) {
        ServerResult<PageSliceResult<ProductGroupListGetResponseDto>> result = ServerResult.ok(productApiService.getProductGroupList(PageRequest.of(page, pageSize)));

        return new ResponseEntity<>(result, result.status());
    }

    /**
     * 상품 그룹 체크 리스트를 조회한다.
     */
    @GetMapping(value = {"/product-groups/{productGroupId}/checklist"})
    public ResponseEntity<ServerResult<ProductGroupCheckListGetResponseDto>> getEventChecklistById(
        @PathVariable(required = true) Long productGroupId
    ) {
        ServerResult<ProductGroupCheckListGetResponseDto> result = ServerResult.ok(productApiService.getProductGroupCheckList(productGroupId));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/product-groups/{productGroupId}/option-groups"})
//    @GetMapping(value = {"/option-groups"})
    public ResponseEntity<ServerResult<List<ProductOptionGroupListGetResponseDto>>> getProductOptionGroupList(
        @PathVariable(required = true) Long productGroupId
    ) {
        ServerResult<List<ProductOptionGroupListGetResponseDto>> result = ServerResult.ok(productApiService.getProductOptionGroupList(productGroupId));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/product-groups/{productGroupId}/option-group-applications"})
//    @GetMapping(value = {"/option-group-applications"})
    public ResponseEntity<ServerResult<List<ProductOptionGroupApplicationListGetResponseDto>>> getProductOptionGroupApplicationList(
        @PathVariable(required = true) Long productGroupId
    ) {
        ServerResult<List<ProductOptionGroupApplicationListGetResponseDto>> result = ServerResult.ok(productApiService.getProductOptionGroupApplicationList(productGroupId));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @PatchMapping(value = {"/product-groups/{productGroupId}/state"})
    public ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> changeProductGroupState(
        @PathVariable(required = true) Long productGroupId,
        @RequestBody(required = true) ProductGroupStateChangeRequestDto productGroupStateDto
    ) {
        ServerResult<ProductGroupPathGetResponseDto> result = ServerResult.ok(productApiService.changeProductGroupState(productGroupId, productGroupStateDto));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @PatchMapping(value = {"/product-groups/{productGroupId}/program"})
    public ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> changeProductGroupProgram(
        @PathVariable(required = true) Long productGroupId,
        @RequestBody(required = true) ProductProgramChangeRequestDto productProgramDto
    ) {
        ServerResult<ProductGroupPathGetResponseDto> result = ServerResult.ok(productApiService.changeProductProgram(productGroupId, productProgramDto));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @PatchMapping(value = {"/product-groups/{productGroupId}/program-detail"})
    public ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> changeProductGroupProgramDetail(
        @PathVariable(required = true) Long productGroupId,
        @RequestBody(required = true) ProductProgramDetailChangeRequestDto productProgramDetailDto
    ) {
        ServerResult<ProductGroupPathGetResponseDto> result = ServerResult.ok(productApiService.changeProductProgramDetail(productGroupId, productProgramDetailDto));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @PatchMapping(value = {"/product-groups/{productGroupId}/products/{productId}/options/apply"})
//    @PatchMapping(value = {"/option-groups/apply"})
    public ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> applyProductOptionGroup(
        @PathVariable(required = true) Long productGroupId,
        @PathVariable(required = true) Long productId,
        @RequestBody(required = true) ProductOptionGroupChangeRequestDto productOptionDto
    ) {
        ServerResult<ProductGroupPathGetResponseDto> result = ServerResult.ok(productApiService.applyProductOptionGroup(productGroupId, productId, productOptionDto));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @PatchMapping(value = {"/product-groups/{productGroupId}/products/{productId}/options/apply-cancel"})
//    @PatchMapping(value = {"/option-groups/apply-cancellation"})
    public ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> applyCancelProductOptionGroup(
        @PathVariable(required = true) Long productGroupId,
        @PathVariable(required = true) Long productId,
        @RequestBody(required = true) ProductOptionGroupChangeRequestDto productOptionDto
    ) {
        ServerResult<ProductGroupPathGetResponseDto> result = ServerResult.ok(productApiService.applyCancelProductOptionGroup(productGroupId, productId, productOptionDto));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @DeleteMapping(value = {"/product-groups/{productGroupId}"})
    public ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> deleteProductGroup(
        @PathVariable(required = true) Long productGroupId
    ) {
        ServerResult<ProductGroupPathGetResponseDto> result = ServerResult.ok(productApiService.deleteProductGroup(productGroupId));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @DeleteMapping(value = {"/product-groups/{productGroupId}/products/{productId}"})
//    @DeleteMapping(value = {"/products/{productId}"})
    public ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> deleteProduct(
        @PathVariable(required = true) Long productGroupId,
        @PathVariable(required = true) Long productId
    ) {
        ServerResult<ProductGroupPathGetResponseDto> result = ServerResult.ok(productApiService.deleteProduct(productGroupId, productId));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @DeleteMapping(value = {"/product-groups/{productGroupId}/options/{optionGroupId}"})
//    @DeleteMapping(value = {"/option-groups/{optionGroupId}"})
    public ResponseEntity<ServerResult<ProductGroupPathGetResponseDto>> deleteOptionGroup(
        @PathVariable(required = true) Long productGroupId,
        @PathVariable(required = true) Long optionGroupId
    ) {
        ServerResult<ProductGroupPathGetResponseDto> result = ServerResult.ok(productApiService.deleteOptionGroup(productGroupId, optionGroupId));

        return new ResponseEntity<>(result, result.status());
    }
}