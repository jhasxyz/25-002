package app.orbit.api.user.domain.product.service.logic;

import app.orbit.api.user.domain.product.payload.response.OptionGroupListGetResponseDto;
import app.orbit.api.user.domain.product.payload.response.ProductGroupGetResponseDto;
import app.orbit.api.user.domain.product.payload.response.ProductGroupListGetResponseDto;
import app.orbit.api.user.domain.product.payload.response.ProductListGetResponseDto;
import app.orbit.api.user.domain.product.service.ProductApiService;
import app.orbit.core.domain.product.db.entity.OptionGroup;
import app.orbit.core.domain.product.db.entity.Product;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.product.db.entity.ProductOptionGroup;
import app.orbit.core.domain.product.exception.ProductException;
import app.orbit.core.domain.product.exception.type.ProductExceptionResultType;
import app.orbit.core.domain.product.db.repository.ProductGroupQuery;
import app.orbit.core.domain.product.db.repository.ProductQuery;
import app.orbit.core.global.dto.page.PageSliceResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductApiServiceLogic implements ProductApiService {
    private final ProductQuery productQuery;
    private final ProductGroupQuery productGroupQuery;

    @Override
    @Transactional(readOnly = true)
    public ProductGroupGetResponseDto getProductGroup(Long productGroupId) {
        // 상품 그룹을 조회한다.
        ProductGroup productGroup = productGroupQuery.queryGetProductGroupByProductGroupId(productGroupId);
        // 상품 그룹이 전시 준비 중인 상태인 경우
        if (productGroup.isDisplayPreparing()) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_GROUP_NOT_ACCESSIBLE_BY_DISPLAY_PREPARING_STATE);
        }

        return ProductGroupGetResponseDto.create(productGroup);
    }

    @Override
    @Transactional(readOnly = true)
    public PageSliceResult<ProductGroupListGetResponseDto> getProductGroupList(String productSearch, Pageable pageable) {
        // 상품 그룹 페이지 목록을 조회한다.
        Slice<ProductGroupListGetResponseDto> productGroupResultDtos = productGroupQuery.queryGetProductGroupsSliceByProductGroupSearch(productSearch, pageable).map(ProductGroupListGetResponseDto::create);

        return PageSliceResult.create(productGroupResultDtos);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductListGetResponseDto> getProductList(Long productGroupId) {
        // 상품 그룹을 조회한다.
        ProductGroup productGroup = productGroupQuery.queryGetProductGroupByProductGroupId(productGroupId);
        // 상품 그룹에 속한 상품 목록을 조회한다.
        List<Product> products = productQuery.queryGetProductsByProductGroupId(productGroup.getId());

        return ProductListGetResponseDto.createAll(products);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OptionGroupListGetResponseDto> getOptionList(Long productGroupId, Long productId) {
        // 상품을 조회한다.
        Product product = productQuery.queryGetProductByProductGroupIdAndProductId(productGroupId, productId);
        // 상품에 속한 옵션 그룹 목록을 조회한다.
        List<OptionGroup> optionGroups = product.getProductOptionGroups().stream().map(ProductOptionGroup::getOptionGroup).toList();

        return OptionGroupListGetResponseDto.createAll(optionGroups);
    }
}