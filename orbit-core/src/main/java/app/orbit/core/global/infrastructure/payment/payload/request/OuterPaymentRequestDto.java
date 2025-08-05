package app.orbit.core.global.infrastructure.payment.payload.request;

import java.io.Serializable;

/**
 * 주문 결제 승인
 * @param orderId 주문 ID
 * @param paymentKey 결제 키
 * @param amount 결제 금액
 */
public record OuterPaymentRequestDto(
    String orderId,
    String paymentKey,
    Long amount
) implements Serializable {

    public static OuterPaymentRequestDto create(String orderCode, String paymentKey, Integer paymentAmount) {
        return new OuterPaymentRequestDto(
                orderCode,
                paymentKey,
                paymentAmount.longValue()
        );
    }
}