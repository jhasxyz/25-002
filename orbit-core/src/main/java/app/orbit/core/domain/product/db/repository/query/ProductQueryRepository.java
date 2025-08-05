package app.orbit.core.domain.product.db.repository.query;

import app.orbit.core.domain.product.db.entity.Product;
import app.orbit.core.domain.product.db.repository.querydsl.ProductQuerydslRepository;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 상품 쿼리 인터페이스
 */
public interface ProductQueryRepository extends JpaRepository<Product, Long>, ProductQuerydslRepository {
    // ...
}