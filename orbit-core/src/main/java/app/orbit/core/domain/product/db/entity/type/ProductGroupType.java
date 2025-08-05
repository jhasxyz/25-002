package app.orbit.core.domain.product.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 상품 그룹 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum ProductGroupType {

    /**
     * 공연
     */
    PERFORMANCE("PERFORMANCE", "공연"),

    /**
     * 전시 [아트, 아트 컬쳐, ...]
     */
    EXHIBITION("EXHIBITION", "전시");

    private final String code;
    private final String content;

    public Boolean isPerformance() {
        return this == PERFORMANCE;
    }

    public Boolean isExhibition() {
        return this == EXHIBITION;
    }

    public Boolean is(ProductGroupType type) {
        return this == type;
    }
}