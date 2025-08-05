package app.orbit.core.domain.product.db.repository.querydsl.logic;

import app.orbit.core.domain.product.db.entity.OptionGroup;
import app.orbit.core.domain.product.db.entity.QOptionGroup;
import app.orbit.core.domain.product.db.entity.type.OptionGroupStateType;
import app.orbit.core.domain.product.db.repository.querydsl.OptionGroupQuerydslRepository;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

/**
 * 옵션 그룹 쿼리 클래스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@SuppressWarnings(value = {"ALL"})
public class OptionGroupQuerydslRepositoryLogic implements OptionGroupQuerydslRepository {
    private final JPAQueryFactory queryFactory;
    private final QOptionGroup optionGroup = QOptionGroup.optionGroup;

    @Override
    @Transactional(readOnly = true)
    public Optional<OptionGroup> getOptionGroupByProductGroupIdAndOptionGroupId(Long productGroupId, Long optionGroupId, OptionGroupStateType optionGroupStateType) {
        OptionGroup queryResult = queryFactory.select(optionGroup).from(optionGroup)
                .where(optionGroup.productGroup.id.eq(productGroupId), optionGroup.id.eq(optionGroupId), optionGroup.stateType.eq(optionGroupStateType))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OptionGroup> getOptionsByProductGroupId(Long productGroupId, OptionGroupStateType optionGroupStateType) {
        List<OptionGroup> queryResults = queryFactory.select(optionGroup).from(optionGroup)
                .where(optionGroup.productGroup.id.eq(productGroupId), optionGroup.stateType.eq(optionGroupStateType))
                .fetch();

        return queryResults;
    }
}