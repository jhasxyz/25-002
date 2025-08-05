package app.orbit.core.domain.settlement.db.repository.querydsl.logic;

import app.orbit.core.domain.settlement.db.entity.QSettlement;
import app.orbit.core.domain.settlement.db.entity.Settlement;
import app.orbit.core.domain.settlement.db.repository.querydsl.SettlementQuerydslRepository;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * 정산 쿼리 클래스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@SuppressWarnings(value = {"ALL"})
public class SettlementQuerydslRepositoryLogic implements SettlementQuerydslRepository {
    private final JPAQueryFactory queryFactory;
    private final QSettlement settlement = QSettlement.settlement;

    @Override
    @Transactional(readOnly = true)
    public List<Settlement> getSettlementsByProductGroupId(Long productGroupId) {
        List<Settlement> queryResults = queryFactory.select(settlement).from(settlement)
                .where(settlement.productGroup.id.eq(productGroupId))
                .fetch();

        return queryResults;
    }

    @Override
    @Transactional
    public void deleteSettlementsByProductGroupId(Long productGroupId) {
        Long queryResult = queryFactory.delete(settlement)
                .where(settlement.productGroup.id.eq(productGroupId))
                .execute();
    }
}