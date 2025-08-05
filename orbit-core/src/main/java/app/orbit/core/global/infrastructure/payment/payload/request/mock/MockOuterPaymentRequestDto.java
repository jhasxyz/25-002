package app.orbit.core.global.infrastructure.payment.payload.request.mock;

import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;

public record MockOuterPaymentRequestDto(
    String orderId,
    String paymentKey,
    Long amount
) implements ServerRequestPayload, Serializable {

    public static MockOuterPaymentRequestDto create(String orderCode, String paymentKey, Integer paymentAmount) {
        return new MockOuterPaymentRequestDto(
                orderCode,
                paymentKey,
                paymentAmount.longValue()
        );
    }
}