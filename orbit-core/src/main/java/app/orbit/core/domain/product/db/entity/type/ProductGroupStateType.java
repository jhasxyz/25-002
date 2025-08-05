package app.orbit.core.domain.product.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 상품 그룹 상태 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum ProductGroupStateType {

    /**
     * 전시 준비 중
     */
    DISPLAY_PREPARING("DISPLAY_PREPARING", "전시 준비 중"),

    /**
     * 전시 중
     */
    DISPLAYED("DISPLAYED", "전시 중"),

    /**
     * 정산 중
     */
    SETTLING("SETTLING", "정산 중"),

    /**
     * 전시 종료
     */
    DISPLAY_CLOSED("DISPLAY_CLOSED", "전시 종료"),

    /**
     * 삭제
     */
    DELETED("DELETED", "삭제");

    private final String code;
    private final String content;

    public Boolean isDisplayPreparing() {
        return this == DISPLAY_PREPARING;
    }

    public Boolean isDisplayed() {
        return this == DISPLAYED;
    }

    public Boolean isSettling() {
        return this == SETTLING;
    }

    public Boolean isDisplayClosed() {
        return this == DISPLAY_CLOSED;
    }

    public Boolean isDeleted() {
        return this == DELETED;
    }

    public Boolean is(ProductGroupStateType type) {
        return this == type;
    }
}