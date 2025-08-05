package app.orbit.core.global.infrastructure.payment.payload.response;

import java.io.Serializable;

/**
 * 결제 카드 정보
 */
public record OuterPaymentCardDto(
    Long amount,
    Long installmentPlanMonths,
    String number,
    String approveNo,
    String cardType,
    String ownerType,
    String interestPayer,
    String issuerCode,
    String acquirerCode,
    String acquireStatus,
    Boolean useCardPoint,
    Boolean isInterestFree
) implements Serializable {
    // ...
}