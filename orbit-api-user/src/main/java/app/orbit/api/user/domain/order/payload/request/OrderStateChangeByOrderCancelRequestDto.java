package app.orbit.api.user.domain.order.payload.request;

import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;

/**
 * 주문 취소 요청
 * @param code 주문 코드
 */
public record OrderStateChangeByOrderCancelRequestDto(
    String code
) implements ServerRequestPayload, Serializable {
    // ...
}