package app.orbit.core.domain.settlement.db.repository.querydsl.logic;

import app.orbit.core.domain.settlement.db.entity.QSettlementGroup;
import app.orbit.core.domain.settlement.db.entity.SettlementGroup;
import app.orbit.core.domain.settlement.db.repository.querydsl.SettlementGroupQuerydslRepository;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

/**
 * 정산 그룹 쿼리 클래스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@SuppressWarnings(value = {"ALL"})
public class SettlementGroupQuerydslRepositoryLogic implements SettlementGroupQuerydslRepository {
    private final JPAQueryFactory queryFactory;
    private final QSettlementGroup settlementGroup = QSettlementGroup.settlementGroup;

    @Override
    @Transactional(readOnly = true)
    public Optional<SettlementGroup> getSettlementGroupByProductGroupId(Long productGroupId) {
        SettlementGroup queryResult = queryFactory.select(settlementGroup).from(settlementGroup)
                .where(settlementGroup.productGroup.id.eq(productGroupId))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }

    @Override
    @Transactional
    public void deleteSettlementGroupByProductGroupId(Long productGroupId) {
        Long queryResult = queryFactory.delete(settlementGroup)
                .where(settlementGroup.productGroup.id.eq(productGroupId))
                .execute();
    }
}