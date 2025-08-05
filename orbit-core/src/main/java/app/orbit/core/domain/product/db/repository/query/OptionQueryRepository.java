package app.orbit.core.domain.product.db.repository.query;

import app.orbit.core.domain.product.db.entity.Option;
import app.orbit.core.domain.product.db.repository.querydsl.OptionQuerydslRepository;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 옵션 쿼리 인터페이스
 */
public interface OptionQueryRepository extends JpaRepository<Option, Long>, OptionQuerydslRepository {
    // ...
}