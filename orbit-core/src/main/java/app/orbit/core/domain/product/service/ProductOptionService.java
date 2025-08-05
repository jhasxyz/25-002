package app.orbit.core.domain.product.service;

import app.orbit.core.domain.product.db.entity.OptionGroup;
import app.orbit.core.domain.product.db.entity.Product;

/**
 * 상품 옵션 서비스 인터페이스
 */
public interface ProductOptionService {

    /**
     * 옵션 그룹을 적용한다. [+ RedissonLock]
     */
    Product applyOptionGroup(
        Long productGroupId,
        Long productId,
        Long optionGroupId
    );

    /**
     * 옵션 그룹을 적용한다. [+ RedissonLock]
     */
    Product applyOptionGroup(
        Product product,
        OptionGroup optionGroup
    );

    /**
     * 옵션 그룹을 적용 취소한다. [+ RedissonLock]
     */
    Product applyCancelOptionGroup(
        Long productGroupId,
        Long productId,
        Long optionGroupId
    );

    /**
     * 옵션 그룹을 적용 취소한다. [+ RedissonLock]
     */
    Product applyCancelOptionGroup(
        Product product,
        OptionGroup optionGroup
    );
}