package app.orbit.core.domain.product.service;

import app.orbit.core.domain.product.db.entity.OptionGroup;

/**
 * 옵션 서비스 인터페이스
 */
public interface OptionService {

    /**
     * 옵션 그룹을 생성한다.
     */
    OptionGroup createOptionGroup(
        OptionGroup optionGroup
    );

    /**
     * 옵션 그룹을 삭제한다.
     */
    OptionGroup deleteOptionGroup(
        Long productGroupId,
        Long optionGroupId
    );
}