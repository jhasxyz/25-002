package app.orbit.core.domain.product.service.logic;

import app.orbit.core.domain.product.db.entity.OptionGroup;
import app.orbit.core.domain.product.service.OptionService;
import app.orbit.core.domain.product.db.repository.OptionGroupQuery;
import app.orbit.core.domain.product.db.repository.ProductQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 옵션 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OptionServiceLogic implements OptionService {
    private final ProductQuery productQuery;
    private final OptionGroupQuery optionGroupQuery;

    @Override
    @Transactional
    public OptionGroup createOptionGroup(OptionGroup optionGroup) {
        return optionGroupQuery.querySave(optionGroup);
    }

    @Override
    @Transactional
    public OptionGroup deleteOptionGroup(Long productGroupId, Long optionGroupId) {
        // 옵션 그룹을 조회한다.
        OptionGroup optionGroup = optionGroupQuery.queryGetOptionGroupByProductGroupIdAndOptionGroupId(productGroupId, optionGroupId);
        // 옵션 그룹을 삭제한다.
        optionGroup.deleteOptionGroup(productQuery.queryGetProductsByProductGroupId(productGroupId));

        return optionGroup;
    }
}