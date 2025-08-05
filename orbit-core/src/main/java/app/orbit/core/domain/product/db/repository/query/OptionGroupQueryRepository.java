package app.orbit.core.domain.product.db.repository.query;

import app.orbit.core.domain.product.db.entity.OptionGroup;
import app.orbit.core.domain.product.db.repository.querydsl.OptionGroupQuerydslRepository;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 옵션 그룹 쿼리 인터페이스
 */
public interface OptionGroupQueryRepository extends JpaRepository<OptionGroup, Long>, OptionGroupQuerydslRepository {
    // ...
}