package app.orbit.core.global.infrastructure.payment.payload.response;

import java.io.Serializable;

/**
 * 카드 프로모션 정보 [카드사, 퀵계좌이체의 할인 프로모션]
 * @param amount 할인 프로모션을 적용한 결제 금액
 */
public record OuterPaymentCardPromotionDto(
    Long amount
) implements Serializable {
    // ...
}