package app.orbit.core.global.infrastructure.payment.payload.response;

import java.io.Serializable;

/**
 * 결제창 정보
 * @param url 결제창 URL
 */
public record OuterPaymentCheckoutDto(
    String url
) implements Serializable {
    // ...
}