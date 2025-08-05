package app.orbit.core.domain.product.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 옵션 그룹 상태 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum OptionGroupStateType {

    /**
     * 전시 중
     */
    DISPLAYED("DISPLAYED", "전시 중"),

    /**
     * 삭제
     */
    DELETED("DELETED", "삭제");

    private final String code;
    private final String content;

    public Boolean isDisplayed() {
        return this == DISPLAYED;
    }

    public Boolean isDeleted() {
        return this == DELETED;
    }

    public Boolean is(OptionGroupStateType type) {
        return this == type;
    }
}