package app.orbit.core.domain.promotion.exception.type;

import app.orbit.core.global.exception.ServerExceptionResultType;
import app.orbit.core.global.exception.meta.ServerExceptionDocsDescription;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 프로모션 관련 예외 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum PromotionExceptionResultType implements ServerExceptionResultType {

    @ServerExceptionDocsDescription(value = "")
    COUPON_ALREADY_ISSUED("", "이미 발급된 쿠폰입니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    COUPON_ALREADY_USED("", "이미 사용된 쿠폰입니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    COUPON_ALREADY_USE_CANCELED("", "이미 사용 취소된 쿠폰입니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    COUPON_DISCOUNT_TYPE_NOT_VALID("", "쿠폰 할인 유형이 잘못되었습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    COUPON_DISCOUNT_FIXED_PRICE_NOT_VALID("", "쿠폰 할인 유형(고정 가격 할인)이 잘못되었습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    COUPON_DISCOUNT_FIXED_PRICE_RATE_NOT_VALID("", "쿠폰 할인 유형(고정 가격 비율 할인)이 잘못되었습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    COUPON_ISSUE_PERIOD_NOT_MATCH("", "쿠폰 발급 시간이 아닙니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    COUPON_ISSUE_USER_NOT_MATCH("", "쿠폰 발급 회원이 일치하지 않습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    COUPON_PROMOTION_STOCK_NOT_LEFT("", "쿠폰 프로모션 재고가 부족합니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    ORDER_AMOUNT_NOT_LESS_THEN_DISCOUNT_AMOUNT("", "주문 금액이 할인 금액보다 작습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    ORDER_AMOUNT_NOT_LESS_THEN_DISCOUNT_RULE_AMOUNT("", "주문 금액이 할인 기준 금액보다 작습니다", 400),

    @ServerExceptionDocsDescription(value = "")
    COUPON_NOT_EXISTED("", "쿠폰을 찾을 수 없습니다.", 404),

    @ServerExceptionDocsDescription(value = "")
    COUPON_PROMOTION_NOT_EXISTED("", "쿠폰 프로모션을 찾을 수 없습니다.", 404),

    @ServerExceptionDocsDescription(value = "")
    COUPON_PROMOTION_NUMBER_ALREADY_EXISTED("", "이미 등록된 쿠폰 프로모션 번호입니다.", 409);

    private final String code;
    private final String message;
    private final Integer status;

    @Override
    public String getDescription() throws NoSuchFieldException {
        return "";
    }
}