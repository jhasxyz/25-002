package app.orbit.core.domain.product.db.repository.querydsl;

import app.orbit.core.domain.product.db.entity.Product;
import app.orbit.core.domain.product.db.entity.type.ProductStateType;
import java.util.List;
import java.util.Optional;

/**
 * 상품 쿼리 인터페이스
 */
public interface ProductQuerydslRepository {

    /**
     * 상품을 확인한다.
     */
    Boolean getProductExistenceByProductGroupId(
            Long productGroupId
    );

    /**
     * 상품을 조회한다.
     */
    Optional<Product> getProductByProductId(
        Long productId,
        ProductStateType productStateType
    );

    /**
     * 상품을 조회한다.
     */
    Optional<Product> getProductByProductGroupIdAndProductId(
        Long productGroupId,
        Long productId,
        ProductStateType productStateType
    );

    /**
     * 상품 목록을 조회한다.
     */
    List<Product> getProductsByProductGroupId(
        Long productGroupId,
        ProductStateType productStateType
    );
}