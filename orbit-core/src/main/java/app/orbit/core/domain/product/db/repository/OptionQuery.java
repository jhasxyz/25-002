package app.orbit.core.domain.product.db.repository;

import app.orbit.core.domain.product.db.entity.Option;
import app.orbit.core.domain.product.db.repository.query.OptionQueryRepository;
import app.orbit.core.domain.product.exception.ProductException;
import app.orbit.core.domain.product.exception.type.ProductExceptionResultType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * 옵션 쿼리 핸들러 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OptionQuery {
    private final OptionQueryRepository optionQueryRepository;

    /**
     * 옵션을 조회한다.
     */
    @Transactional(readOnly = true)
    public Option queryGetOptionByOptionId(Long optionId) {
        return optionQueryRepository.getOptionByOptionId(optionId).orElseThrow(() -> new ProductException(ProductExceptionResultType.OPTION_NOT_EXISTED));
    }
}