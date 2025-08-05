package app.orbit.core.domain.promotion.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 쿠폰 상태 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum CouponStateType {

    USE_Y("USE_Y", "사용"),

    USE_N("USE_N", "미사용");

    private final String code;
    private final String content;

    public Boolean isUseY() {
        return this == USE_Y;
    }

    public Boolean isUseN() {
        return this == USE_N;
    }

    public Boolean is(CouponStateType type) {
        return this == type;
    }
}