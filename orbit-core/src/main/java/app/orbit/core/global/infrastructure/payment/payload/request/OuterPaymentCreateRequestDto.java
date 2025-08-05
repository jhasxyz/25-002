package app.orbit.core.global.infrastructure.payment.payload.request;

import java.io.Serializable;

/**
 * 주문 결제
 * @param orderId 주문 ID
 * @param orderName 주문 이름
 * @param method 결제 방식
 * @param amount 결제 금액
 * @param successUrl 결제 성공 리다이렉트 URL
 * @param failUrl 결제 실패 리다이렉트 URL
 */
public record OuterPaymentCreateRequestDto(
    String orderId,
    String orderName,
    String method,
    Long amount,
    String successUrl,
    String failUrl
) implements Serializable {

    public static OuterPaymentCreateRequestDto create(String orderCode, String orderName, Integer paymentAmount) {
        return new OuterPaymentCreateRequestDto(
                orderCode,
                orderName,
                "카드",
                paymentAmount.longValue(),
                "http://localhost:8001/successUrl",
                "http://localhost:8001/failurl"
        );
    }
}