package app.orbit.core.domain.product.db;

import app.orbit.core.domain.product.db.entity.Product;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 상품 유효성 검증 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ProductValidator {

    /**
     * 상품 생성을 검증한다.
     */
    public void validateProductCreate(Product product) {
        product.validateProductSaleType();
    }

    /**
     * 상품 그룹 생성을 검증한다.
     */
    public void validateProductGroupCreate(ProductGroup productGroup) {
        // ...
    }
}