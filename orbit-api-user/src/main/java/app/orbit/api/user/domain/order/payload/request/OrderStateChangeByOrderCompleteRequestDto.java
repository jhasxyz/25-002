package app.orbit.api.user.domain.order.payload.request;

import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;

/**
 * 주문 완료 요청
 * @param code 주문 코드
 * @param paymentKey 결제 키
 * @param paymentAmount 결제 금액
 */
public record OrderStateChangeByOrderCompleteRequestDto(
    String code,
    String paymentKey,
    Integer paymentAmount
) implements ServerRequestPayload, Serializable {
    // ...
}