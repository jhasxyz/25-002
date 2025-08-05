package app.orbit.core.domain.product.db.repository;

import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.product.db.entity.type.ProductGroupStateType;
import app.orbit.core.domain.product.db.repository.query.ProductGroupQueryRepository;
import app.orbit.core.domain.product.exception.ProductException;
import app.orbit.core.domain.product.exception.type.ProductExceptionResultType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 상품 그룹 쿼리 핸들러 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ProductGroupQuery {
    private final ProductGroupQueryRepository productGroupQueryRepository;

    /**
     * 상품 그룹을 저장한다.
     */
    @Transactional
    public ProductGroup querySave(ProductGroup productGroup) {
        return productGroupQueryRepository.save(productGroup);
    }

    /**
     * 상품 그룹을 조회한다.
     */
    @Transactional(readOnly = true)
    public ProductGroup queryGetProductGroupByProductGroupId(Long productGroupId) {
        return productGroupQueryRepository.getProductGroupByProductGroupId(productGroupId).orElseThrow(() -> new ProductException(ProductExceptionResultType.PRODUCT_GROUP_NOT_EXISTED));
    }

    /**
     * 상품 그룹 목록을 조회한다.
     */
    @Transactional(readOnly = true)
    public List<ProductGroup> queryGetProductGroupsByProductGroupIds(List<Long> productGroupIds) {
        return productGroupQueryRepository.getProductGroupsByProductGroupIds(productGroupIds);
    }

    /**
     * 상품 그룹 목록을 조회한다.
     */
    @Transactional(readOnly = true)
    public List<ProductGroup> queryGetProductGroupsByDateTime(LocalDateTime dateTime, ProductGroupStateType productGroupStateType) {
        return productGroupQueryRepository.getProductGroupsByDateTime(dateTime, productGroupStateType);
    }

    /**
     * 상품 그룹 목록을 조회한다.
     */
    @Transactional(readOnly = true)
    public Page<ProductGroup> queryGetProductGroupsPageByPartnerId(Long partnerId, Pageable pageable) {
        return productGroupQueryRepository.getProductGroupsPageByPartnerId(partnerId, pageable);
    }

    /**
     * 상품 그룹 목록을 조회한다.
     */
    @Transactional(readOnly = true)
    public Slice<ProductGroup> queryGetProductGroupsSliceByPartnerIds(List<Long> partnerIds, Pageable pageable) {
        return productGroupQueryRepository.getProductGroupsSliceByPartnerIds(partnerIds, pageable);
    }

    /**
     * 상품 그룹 목록을 조회한다.
     */
    @Transactional(readOnly = true)
    public Slice<ProductGroup> queryGetProductGroupsSliceByProductGroupSearch(String keyword, Pageable pageable) {
        return productGroupQueryRepository.getProductGroupsSliceByProductGroupSearch(keyword, pageable);
    }
}