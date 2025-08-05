package app.orbit.core.domain.product.service.logic;

import app.orbit.core.domain.product.db.entity.OptionGroup;
import app.orbit.core.domain.product.db.entity.Product;
import app.orbit.core.domain.product.db.repository.query.ProductQueryRepository;
import app.orbit.core.domain.product.service.ProductOptionService;
import app.orbit.core.domain.product.db.repository.OptionGroupQuery;
import app.orbit.core.domain.product.db.repository.ProductQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 상품 옵션 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ProductOptionServiceLogic implements ProductOptionService {
    private final ProductQuery productQuery;
    private final OptionGroupQuery optionGroupQuery;
    private final ProductQueryRepository productQueryRepository;

    @Override
    @Transactional
    public Product applyOptionGroup(Long productGroupId, Long productId, Long optionGroupId) {
        // 상품을 조회한다.
        Product product = productQuery.queryGetProductByProductGroupIdAndProductId(productGroupId, productId);
        // 옵션 그룹을 조회한다.
        OptionGroup optionGroup = optionGroupQuery.queryGetOptionGroupByProductGroupIdAndOptionGroupId(productGroupId, optionGroupId);
        // 상품에 옵션 그룹을 적용한다.
        product.apply(optionGroup);

        return product;
    }

    @Override
    @Transactional
    public Product applyOptionGroup(Product product, OptionGroup optionGroup) {
        // 상품에 옵션 그룹을 적용한다.
        product.apply(optionGroup);

        return product;
    }

    @Override
    @Transactional
    public Product applyCancelOptionGroup(Long productGroupId, Long productId, Long optionGroupId) {
        // 상품을 조회한다.
        Product product = productQuery.queryGetProductByProductGroupIdAndProductId(productGroupId, productId);
        // 옵션 그룹을 조회한다.
        OptionGroup optionGroup = optionGroupQuery.queryGetOptionGroupByProductGroupIdAndOptionGroupId(productGroupId, optionGroupId);
        // 상품에 옵션 그룹을 적용 취소한다.
        product.applyCancel(optionGroup);

        return product;
    }

    @Override
    @Transactional
    public Product applyCancelOptionGroup(Product product, OptionGroup optionGroup) {
        // 상품에 옵션 그룹을 적용 취소한다.
        product.applyCancel(optionGroup);

        return product;
    }
}