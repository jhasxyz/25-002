package app.orbit.core.global.infrastructure.payment.payload.response;

import java.io.Serializable;

public record OuterPaymentSettlementFeeDto(
    Long fee, // 수수료 금액
    String type // 수수료 유형 [BASE, INSTALLMENT, INSTALLMENT_DISCOUNT, POINT_SAVING, ETC]
) implements Serializable {
    // ...
}