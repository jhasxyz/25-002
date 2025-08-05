package app.orbit.core.domain.product.db.repository.querydsl.logic;

import app.orbit.core.domain.product.db.entity.Product;
import app.orbit.core.domain.product.db.entity.QProduct;
import app.orbit.core.domain.product.db.entity.type.ProductStateType;
import app.orbit.core.domain.product.db.repository.querydsl.ProductQuerydslRepository;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

/**
 * 상품 쿼리 클래스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@SuppressWarnings(value = {"ALL"})
public class ProductQuerydslRepositoryLogic implements ProductQuerydslRepository {
    private final JPAQueryFactory queryFactory;
    private final QProduct product = QProduct.product;

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> getProductByProductId(Long productId, ProductStateType productStateType) {
        Product queryResult = queryFactory.select(product).from(product)
                .where(product.id.eq(productId), product.stateType.eq(productStateType))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> getProductByProductGroupIdAndProductId(Long productGroupId, Long productId, ProductStateType productStateType) {
        Product queryResult = queryFactory.select(product).from(product)
                .where(product.productGroup.id.eq(productGroupId), product.id.eq(productId), product.stateType.eq(productStateType))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }

    @Override
    @Transactional(readOnly = true)
    public Boolean getProductExistenceByProductGroupId(Long productGroupId) {
        Integer queryResult = queryFactory.selectOne()
                .from(product)
                .where(product.productGroup.id.eq(productGroupId))
                .fetchFirst();

        return queryResult != null;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> getProductsByProductGroupId(Long productGroupId, ProductStateType productStateType) {
        List<Product> queryResults = queryFactory.select(product).from(product)
                .where(product.productGroup.id.eq(productGroupId), product.stateType.eq(productStateType))
                .fetch();

        return queryResults;
    }
}