package app.orbit.core.domain.settlement.db.repository.query;

import app.orbit.core.domain.settlement.db.entity.Settlement;
import app.orbit.core.domain.settlement.db.repository.querydsl.SettlementQuerydslRepository;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 정산 쿼리 인터페이스
 */
public interface SettlementQueryRepository extends JpaRepository<Settlement, Long>, SettlementQuerydslRepository {
    // ...
}