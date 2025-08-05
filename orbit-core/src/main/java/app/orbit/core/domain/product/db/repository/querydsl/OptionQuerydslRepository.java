package app.orbit.core.domain.product.db.repository.querydsl;

import app.orbit.core.domain.product.db.entity.Option;
import java.util.Optional;

/**
 * 옵션 쿼리 인터페이스
 */
public interface OptionQuerydslRepository {

    /**
     * 옵션을 조회한다.
     */
    Optional<Option> getOptionByOptionId(
        Long optionId
    );
}