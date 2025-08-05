package app.orbit.core.domain.order.exception.type;

import app.orbit.core.global.exception.ServerExceptionResultType;
import app.orbit.core.global.exception.meta.ServerExceptionDocsDescription;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 주문 관련 예외 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum OrderExceptionResultType implements ServerExceptionResultType {

    @ServerExceptionDocsDescription(value = "")
    ORDER_USER_NOT_MATCH("", "주문 회원이 일치하지 않습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    ORDER_NOT_CANCELABLE("", "주문을 취소할 수 없습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    ORDER_PAYMENT_REFUNDABLE_DATE_ALREADY_PASSED("", "주문을 결제 환불할 수 있는 기한을 지났습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    ORDER_PAYMENT_AMOUNT_NOT_MATCH("", "주문 결제 금액이 일치하지 않습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    ORDER_PAYMENT_AMOUNT_NOT_VALID("", "주문 결제 금액이 잘못되었습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    ORDER_NOT_READY_STATE("", "주문 준비 상태의 주문이 아닙니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    ORDER_PAYMENT_REQUIRED("", "결제가 필요한 주문입니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    ORDER_PAYMENT_NOT_REQUIRED("", "결제가 필요하지 않은 주문입니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    ORDER_PRODUCT_NOT_VALID("", "주문 상품이 잘못되었습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    ORDER_PRODUCT_OPTION_NOT_VALID("", "주문 상품 옵션이 잘못되었습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    ORDER_NOT_EXISTED("", "주문을 찾을 수 없습니다.", 404),

    @ServerExceptionDocsDescription(value = "")
    ORDER_PRODUCT_NOT_EXISTED("", "주문 상품을 찾을 수 없습니다.", 404);

    private final String code;
    private final String message;
    private final Integer status;

    @Override
    public String getDescription() throws NoSuchFieldException {
        return "";
    }
}