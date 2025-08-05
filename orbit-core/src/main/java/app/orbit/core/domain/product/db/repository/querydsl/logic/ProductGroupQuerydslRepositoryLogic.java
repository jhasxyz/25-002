package app.orbit.core.domain.product.db.repository.querydsl.logic;

import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.product.db.entity.QProductGroup;
import app.orbit.core.domain.product.db.entity.type.ProductGroupStateType;
import app.orbit.core.domain.product.db.repository.querydsl.ProductGroupQuerydslRepository;
import app.orbit.core.global.db.rds.JpaUtils;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 상품 그룹 쿼리 클래스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@SuppressWarnings(value = {"ALL"})
public class ProductGroupQuerydslRepositoryLogic implements ProductGroupQuerydslRepository {
    private final JPAQueryFactory queryFactory;
    private final QProductGroup productGroup = QProductGroup.productGroup;

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductGroup> getProductGroupByProductGroupId(Long productGroupId) {
        ProductGroup queryResult = queryFactory.select(productGroup).from(productGroup)
                .where(productGroup.id.eq(productGroupId))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductGroup> getProductGroupsByProductGroupIds(List<Long> productGroupIds) {
        List<ProductGroup> queryResults = queryFactory.select(productGroup).from(productGroup)
                .where(productGroup.id.in(productGroupIds))
                .fetch();

        return queryResults;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductGroup> getProductGroupsByDateTime(LocalDateTime dateTime, ProductGroupStateType productGroupStateType) {
        List<ProductGroup> queryResults = queryFactory.select(productGroup).from(productGroup)
                .where(productGroup.stateType.eq(ProductGroupStateType.DISPLAYED), productGroup.productProgram.period.startDate.before(LocalDate.from(dateTime)))
                .fetch();

        return queryResults;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductGroup> getProductGroupsPageByPartnerId(Long partnerId, Pageable pageable) {
        List<ProductGroup> queryResults = queryFactory.select(productGroup).from(productGroup)
                .where(productGroup.partner.id.eq(partnerId))
                .orderBy(productGroup.id.desc())
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        JPAQuery<Long> queryCountResults = queryFactory.select(productGroup.count()).from(productGroup);

        return JpaUtils.toPage(queryResults, pageable, queryCountResults::fetchOne);
    }

    @Override
    @Transactional(readOnly = true)
    public Slice<ProductGroup> getProductGroupsSliceByPartnerIds(List<Long> partnerIds, Pageable pageable) {
        List<ProductGroup> queryResults = queryFactory.select(productGroup).from(productGroup)
                .where(productGroup.partner.id.in(partnerIds))
                .orderBy(productGroup.stateType.desc(), productGroup.createDateTime.desc())
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize() + 1)
                .fetch();

        return JpaUtils.toSlice(queryResults, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Slice<ProductGroup> getProductGroupsSliceByProductGroupSearch(String productGroupSearch, Pageable pageable) {
        List<ProductGroup> queryResults = queryFactory.select(productGroup).from(productGroup)
                .where(productGroup.stateType.eq(ProductGroupStateType.DISPLAYED), this.containsProductProgramName(productGroupSearch))
                .orderBy(productGroup.createDateTime.desc())
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize() + 1)
                .fetch();

        // 페이지 크기보다 결과 크기가 작을 경우
        final long remainingSize = pageable.getPageSize() - queryResults.size();

        if (remainingSize >= 0) {
            // 부족한 개수만큼 결과 크기를 채운다.
            List<ProductGroup> queryComplementResults = queryFactory.select(productGroup).from(productGroup)
                    .where(productGroup.stateType.eq(ProductGroupStateType.DISPLAY_CLOSED), this.containsProductProgramName(productGroupSearch))
                    .orderBy(productGroup.productProgram.period.startDate.desc())
                    .offset(Math.max(pageable.getOffset() - this.getProductGroupCountByProductGroupSearch(productGroupSearch), 0))
                    .limit(remainingSize + 1)
                    .fetch();

            queryResults.addAll(queryComplementResults);
        }

        return JpaUtils.toSlice(queryResults, pageable);
    }

    private Long getProductGroupCountByProductGroupSearch(String productGroupSearch) {
        return queryFactory.select(productGroup.count()).from(productGroup)
                .where(productGroup.stateType.eq(ProductGroupStateType.DISPLAYED), containsProductProgramName(productGroupSearch))
                .fetchOne();
    }

    private BooleanExpression containsProductProgramName(String productGroupSearch) {
        return (productGroupSearch == null) ? null : productGroup.productProgram.name.containsIgnoreCase(productGroupSearch);
    }
}