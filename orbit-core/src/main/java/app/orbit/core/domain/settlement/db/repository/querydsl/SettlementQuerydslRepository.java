package app.orbit.core.domain.settlement.db.repository.querydsl;

import app.orbit.core.domain.settlement.db.entity.Settlement;
import java.util.List;

/**
 * 정산 쿼리 인터페이스
 */
public interface SettlementQuerydslRepository {

    /**
     * 정산 목록을 조회한다.
     */
    List<Settlement> getSettlementsByProductGroupId(
        Long productGroupId
    );

    /**
     * 정산을 삭제한다.
     */
    void deleteSettlementsByProductGroupId(
        Long productGroupId
    );
}