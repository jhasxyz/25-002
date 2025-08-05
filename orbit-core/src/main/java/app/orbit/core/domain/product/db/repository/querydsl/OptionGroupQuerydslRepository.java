package app.orbit.core.domain.product.db.repository.querydsl;

import app.orbit.core.domain.product.db.entity.OptionGroup;
import app.orbit.core.domain.product.db.entity.type.OptionGroupStateType;
import java.util.List;
import java.util.Optional;

/**
 * 옵션 그룹 쿼리 인터페이스
 */
public interface OptionGroupQuerydslRepository {

    /**
     * 옵션 그룹을 조회한다.
     */
    Optional<OptionGroup> getOptionGroupByProductGroupIdAndOptionGroupId(
        Long productGroupId,
        Long optionGroupId,
        OptionGroupStateType optionGroupStateType
    );

    /**
     * 옵션 그룹 목록을 조회한다.
     */
    List<OptionGroup> getOptionsByProductGroupId(
        Long productGroupId,
        OptionGroupStateType optionGroupStateType
    );
}