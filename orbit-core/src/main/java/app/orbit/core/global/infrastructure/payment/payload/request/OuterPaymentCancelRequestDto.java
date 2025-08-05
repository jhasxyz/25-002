package app.orbit.core.global.infrastructure.payment.payload.request;

import java.io.Serializable;

/**
 * 결제 취소 객체 [전체 취소]
 * @param cancelReason
 */
public record OuterPaymentCancelRequestDto(
    String cancelReason
) implements Serializable {
    // ...
}