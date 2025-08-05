package app.orbit.core.domain.product.db.repository;

import app.orbit.core.domain.product.db.entity.Product;
import app.orbit.core.domain.product.db.entity.type.ProductStateType;
import app.orbit.core.domain.product.db.repository.query.ProductQueryRepository;
import app.orbit.core.domain.product.exception.ProductException;
import app.orbit.core.domain.product.exception.type.ProductExceptionResultType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * 상품 쿼리 핸들러 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ProductQuery {
    private final ProductQueryRepository productQueryRepository;

    /**
     * 상품을 저장한다.
     */
    @Transactional
    public Product querySave(Product product) {
        return productQueryRepository.save(product);
    }

    /**
     * 상품을 확인한다.
     */
    @Transactional(readOnly = true)
    public Boolean queryGetProductExistenceByProductGroupId(Long productGroupId) {
        return productQueryRepository.getProductExistenceByProductGroupId(productGroupId);
    }

    /**
     * 상품을 조회한다.
     */
    @Transactional(readOnly = true)
    public Product queryGetProductByProductId(Long productId) {
        return productQueryRepository.getProductByProductId(productId, ProductStateType.DISPLAYED).orElseThrow(() -> new ProductException(ProductExceptionResultType.PRODUCT_NOT_EXISTED));
    }

    /**
     * 상품을 조회한다.
     */
    @Transactional(readOnly = true)
    public Product queryGetProductByProductGroupIdAndProductId(Long productGroupId, Long productId) {
        return productQueryRepository.getProductByProductGroupIdAndProductId(productGroupId, productId, ProductStateType.DISPLAYED).orElseThrow(() -> new ProductException(ProductExceptionResultType.PRODUCT_NOT_EXISTED));
    }

    /**
     * 상품 목록을 조회한다.
     */
    @Transactional(readOnly = true)
    public List<Product> queryGetProductsByProductGroupId(Long productGroupId) {
        return productQueryRepository.getProductsByProductGroupId(productGroupId, ProductStateType.DISPLAYED);
    }
}