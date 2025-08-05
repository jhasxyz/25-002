package app.orbit.core.domain.settlement.db.repository.querydsl;

import app.orbit.core.domain.settlement.db.entity.SettlementGroup;
import java.util.Optional;

/**
 * 정산 그룹 쿼리 인터페이스
 */
public interface SettlementGroupQuerydslRepository {

    /**
     * 정산 그룹을 조회한다.
     */
    Optional<SettlementGroup> getSettlementGroupByProductGroupId(
        Long productGroupId
    );

    /**
     * 정산 그룹을 삭제한다.
     */
    void deleteSettlementGroupByProductGroupId(
        Long productGroupId
    );
}