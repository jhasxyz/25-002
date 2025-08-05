package app.orbit.core.domain.product.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 옵션 그룹 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum OptionGroupType {

    /**
     * 단일 선택
     */
    SINGLE_CHECK("SINGLE_CHECK", "단일 선택"),

    /**
     * 다중 선택
     */
    MULTIPLE_CHECK("MULTIPLE_CHECK", "다중 선택");

    private final String code;
    private final String content;

    public Boolean isSingleCheck() {
        return this == SINGLE_CHECK;
    }

    public Boolean isMultipleCheck() {
        return this == MULTIPLE_CHECK;
    }

    public Boolean is(OptionGroupType type) {
        return this == type;
    }
}