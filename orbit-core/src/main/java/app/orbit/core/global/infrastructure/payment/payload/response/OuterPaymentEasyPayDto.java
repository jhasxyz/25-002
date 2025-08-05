package app.orbit.core.global.infrastructure.payment.payload.response;

import java.io.Serializable;

/**
 * 간편 결제 정보
 * @param amount 결제 금액 [간편 결제 서비스에 등록된 계좌, 현금성 포인트]
 * @param discountAmount 결제 할인 금액 [간편 결제 서비스에 등록된 쿠폰, 포인트 등]
 * @param provider 간편 결제사 코드
 */
public record OuterPaymentEasyPayDto(
    Long amount,
    Long discountAmount,
    String provider
) implements Serializable {
    // ...
}