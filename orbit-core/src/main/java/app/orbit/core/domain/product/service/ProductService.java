package app.orbit.core.domain.product.service;

import app.orbit.core.domain.product.db.entity.*;
import app.orbit.core.domain.product.db.entity.type.ProductGroupStateType;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 상품 서비스 인터페이스
 */
public interface ProductService {

    /**
     * 상품을 생성한다.
     */
    Product createProduct(
        Product product
    );

    /**
     * 상품 그룹을 생성한다.
     */
    ProductGroup createProductGroup(
        ProductGroup productGroup
    );

    /**
     * 상품 그룹을 수정한다.
     */
    ProductGroup changeProductGroup(
        ProductGroup productGroup,
        ProductPlace productPlace,
        ProductProgram productProgram
    );

    /**
     * 상품 그룹을 수정한다.
     */
    ProductGroup changeProductGroup(
        ProductGroup productGroup,
        ProductProgramDetail productProgramDetail
    );

    /**
     * 상품 그룹 상태를 수정한다.
     */
    ProductGroup changeProductGroupState(
        ProductGroup productGroup,
        ProductGroupStateType productGroupStateType
    );

    /**
     * 상품 그룹 목록 상태를 수정한다.
     */
    List<ProductGroup> changeProductGroupsState(
        LocalDateTime current
    );

    /**
     * 상품을 삭제한다.
     */
    Product deleteProduct(
        Long productGroupId,
        Long productId
    );

    /**
     * 상품 그룹을 삭제한다. [+ RedissonLock]
     */
    ProductGroup deleteProductGroup(
        ProductGroup productGroup
    );
}