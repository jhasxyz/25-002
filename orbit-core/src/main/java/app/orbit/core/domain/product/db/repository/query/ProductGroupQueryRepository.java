package app.orbit.core.domain.product.db.repository.query;

import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.product.db.repository.querydsl.ProductGroupQuerydslRepository;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 상품 그룹 쿼리 인터페이스
 */
public interface ProductGroupQueryRepository extends JpaRepository<ProductGroup, Long>, ProductGroupQuerydslRepository {
    // ...
}