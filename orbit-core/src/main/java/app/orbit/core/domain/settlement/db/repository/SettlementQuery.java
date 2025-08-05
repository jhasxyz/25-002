package app.orbit.core.domain.settlement.db.repository;

import app.orbit.core.domain.settlement.db.entity.Settlement;
import app.orbit.core.domain.settlement.db.repository.query.SettlementQueryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * 정산 쿼리 핸들러 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class SettlementQuery {
    private final SettlementQueryRepository settlementQueryRepository;

    /**
     * 정산을 저장한다.
     */
    @Transactional
    public Settlement querySave(Settlement settlement) {
        return settlementQueryRepository.save(settlement);
    }

    /**
     * 정산 목록을 저장한다.
     */
    @Transactional
    public List<Settlement> querySaveAll(List<Settlement> settlements) {
        return settlementQueryRepository.saveAll(settlements);
    }

    /**
     * 정산 목록을 조회한다.
     */
    @Transactional(readOnly = true)
    public List<Settlement> queryGetSettlementsByProductGroupId(Long productGroupId) {
        return settlementQueryRepository.getSettlementsByProductGroupId(productGroupId);
    }

    /**
     * 정산을 삭제한다.
     */
    @Transactional
    public void queryDeleteSettlementByProductGroupId(Long productGroupId) {
        settlementQueryRepository.deleteSettlementsByProductGroupId(productGroupId);
    }
}