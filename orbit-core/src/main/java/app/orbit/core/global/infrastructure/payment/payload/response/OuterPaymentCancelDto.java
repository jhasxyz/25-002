package app.orbit.core.global.infrastructure.payment.payload.response;

import java.io.Serializable;
import java.time.ZonedDateTime;

/**
 * 결제 취소 정보
 * @param cancelAmount 결제 취소 금액
 * @param taxFreeAmount 취소된 금액 중 면세 금액
 * @param taxExceptionAmount 취소된 금액 중 과세 제외 금액
 * @param easyPayDiscountAmount 간편 결제 서비스의 쿠폰, 포인트 등 적립식 결제 수단에서 취소된 금액
 * @param refundableAmount 결제 취소 후 환불 가능한 잔액
 * @param transactionKey 거래 키
 * @param cancelReason 결제 취소 이유
 * @param cancelStatus 결제 취소 상태
 * @param canceledAt 결제 취소 시점
 */
public record OuterPaymentCancelDto(
     Long cancelAmount,
     Long taxFreeAmount,
     Long taxExceptionAmount,
     Long easyPayDiscountAmount,
     Long refundableAmount,
     String transactionKey,
     String cancelReason,
     String cancelStatus,
     ZonedDateTime canceledAt
) implements Serializable {
    // ...
}