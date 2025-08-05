package app.orbit.core.domain.product.db.repository;

import app.orbit.core.domain.product.db.entity.OptionGroup;
import app.orbit.core.domain.product.db.entity.type.OptionGroupStateType;
import app.orbit.core.domain.product.db.repository.query.OptionGroupQueryRepository;
import app.orbit.core.domain.product.exception.ProductException;
import app.orbit.core.domain.product.exception.type.ProductExceptionResultType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * 옵션 그룹 쿼리 핸들러 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OptionGroupQuery {
    private final OptionGroupQueryRepository optionGroupQueryRepository;

    /**
     * 옵션 그룹을 저장한다.
     */
    @Transactional
    public OptionGroup querySave(OptionGroup optionGroup) {
        return optionGroupQueryRepository.save(optionGroup);
    }

    /**
     * 옵션 그룹을 조회한다.
     */
    @Transactional(readOnly = true)
    public OptionGroup queryGetOptionGroupByProductGroupIdAndOptionGroupId(Long productGroupId, Long optionGroupId) {
        return optionGroupQueryRepository.getOptionGroupByProductGroupIdAndOptionGroupId(productGroupId, optionGroupId, OptionGroupStateType.DISPLAYED).orElseThrow(() -> new ProductException(ProductExceptionResultType.OPTION_GROUP_NOT_EXISTED));
    }

    /**
     * 옵션 그룹 목록을 조회한다.
     */
    @Transactional(readOnly = true)
    public List<OptionGroup> queryGetOptionGroupsByProductGroupId(Long productGroupId) {
        return optionGroupQueryRepository.getOptionsByProductGroupId(productGroupId, OptionGroupStateType.DISPLAYED);
    }
}