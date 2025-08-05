package app.orbit.core.domain.settlement.db.repository.query;

import app.orbit.core.domain.settlement.db.entity.SettlementGroup;
import app.orbit.core.domain.settlement.db.repository.querydsl.SettlementGroupQuerydslRepository;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 정산 그룹 쿼리 인터페이스
 */
public interface SettlementGroupQueryRepository extends JpaRepository<SettlementGroup, Long>, SettlementGroupQuerydslRepository {
    // ...
}