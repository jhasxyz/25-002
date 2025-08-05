package app.orbit.core.global.infrastructure.payment.payload.response;

import java.io.Serializable;

/**
 * 결제 승인 실패 정보
 * @param code 에러 코드
 * @param message 에러 메시지
 */
public record OuterPaymentFailureDto(
    String code,
    String message
) implements Serializable {
    // ...
}