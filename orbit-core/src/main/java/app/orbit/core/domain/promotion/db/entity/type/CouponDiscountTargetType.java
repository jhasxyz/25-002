package app.orbit.core.domain.promotion.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 쿠폰 할인 타겟 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum CouponDiscountTargetType {

    /**
     * 전체 회원
     */
    ALL("ALL", "전체");

    private final String code;
    private final String content;

    public Boolean isAll() {
        return this == ALL;
    }

    public Boolean is(CouponDiscountTargetType type) {
        return this == type;
    }
}