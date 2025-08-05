package app.orbit.core.domain.product.db.repository.querydsl.logic;

import app.orbit.core.domain.product.db.entity.Option;
import app.orbit.core.domain.product.db.entity.QOption;
import app.orbit.core.domain.product.db.repository.querydsl.OptionQuerydslRepository;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

/**
 * 옵션 쿼리 클래스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@SuppressWarnings(value = {"ALL"})
public class OptionQuerydslRepositoryLogic implements OptionQuerydslRepository {
    private final JPAQueryFactory queryFactory;
    private final QOption option = QOption.option;

    @Override
    @Transactional(readOnly = true)
    public Optional<Option> getOptionByOptionId(Long optionId) {
        Option queryResult = queryFactory.select(option).from(option)
                .where(option.id.eq(optionId))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }
}