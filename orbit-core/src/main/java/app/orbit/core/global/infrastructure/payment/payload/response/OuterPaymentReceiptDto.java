package app.orbit.core.global.infrastructure.payment.payload.response;

import java.io.Serializable;

/**
 * 결제 영수증 정보
 * @param url 영수증 URL
 */
public record OuterPaymentReceiptDto(
    String url
) implements Serializable {
    // ...
}