package app.orbit.core.domain.settlement.db.repository;

import app.orbit.core.domain.settlement.db.entity.SettlementGroup;
import app.orbit.core.domain.settlement.db.repository.query.SettlementGroupQueryRepository;
import app.orbit.core.domain.settlement.exception.SettlementException;
import app.orbit.core.domain.settlement.exception.type.SettlementExceptionResultType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * 정산 그룹 쿼리 핸들러 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class SettlementGroupQuery {
    private final SettlementGroupQueryRepository settlementGroupQueryRepository;

    /**
     * 정산 그룹을 저장한다.
     */
    @Transactional
    public SettlementGroup querySave(SettlementGroup settlementGroup) {
        return settlementGroupQueryRepository.save(settlementGroup);
    }

    /**
     * 정산 그룹을 조회한다.
     */
    @Transactional(readOnly = true)
    public SettlementGroup queryGetSettlementGroupByProductGroupId(Long productGroupId) {
        return settlementGroupQueryRepository.getSettlementGroupByProductGroupId(productGroupId).orElseThrow(() -> new SettlementException(SettlementExceptionResultType.SETTLEMENT_GROUP_NOT_EXISTED));
    }

    /**
     * 정산 그룹을 삭제한다.
     */
    @Transactional
    public void queryDeleteSettlementGroupByProductGroupId(Long productGroupId) {
        settlementGroupQueryRepository.deleteSettlementGroupByProductGroupId(productGroupId);
    }
}