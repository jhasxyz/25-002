package app.orbit.core.domain.product.db.repository.querydsl;

import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.product.db.entity.type.ProductGroupStateType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 상품 그룹 쿼리 인터페이스
 */
public interface ProductGroupQuerydslRepository {

    /**
     * 상품 그룹을 조회한다.
     */
    Optional<ProductGroup> getProductGroupByProductGroupId(
        Long productGroupId
    );

    /**
     * 상품 그룹 목록을 조회한다.
     */
    List<ProductGroup> getProductGroupsByProductGroupIds(
        List<Long> productGroupIds
    );

    /**
     * 상품 그룹 목록을 조회한다.
     * - 기간이 만료된 것
     * - 상품 그룹 상태가 진행 중인 것
     */
    List<ProductGroup> getProductGroupsByDateTime(
        LocalDateTime dateTime,
        ProductGroupStateType productGroupStateType
    );

    /**
     * 상품 그룹 목록을 조회한다.
     */
    Page<ProductGroup> getProductGroupsPageByPartnerId(
        Long partnerId,
        Pageable pageable
    );

    /**
     * 상품 그룹 목록을 조회한다.
     */
    Slice<ProductGroup> getProductGroupsSliceByPartnerIds(
        List<Long> partnerIds,
        Pageable pageable
    );

    /**
     * 상품 그룹 목록을 조회한다.
     */
    Slice<ProductGroup> getProductGroupsSliceByProductGroupSearch(
        String keyword,
        Pageable pageable
    );
}