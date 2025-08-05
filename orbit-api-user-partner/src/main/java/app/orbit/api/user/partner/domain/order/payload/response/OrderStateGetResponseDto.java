package app.orbit.api.user.partner.domain.order.payload.response;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.entity.type.OrderStateType;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;

/**
 * 주문 상태 조회 응답
 * @param code 주문 코드
 * @param stateType 주문 상태 유형
 */
public record OrderStateGetResponseDto(
    String code,
    OrderStateType stateType
) implements ServerResponsePayload, Serializable {

    /**
     * 주문 상태 조회 응답을 생성한다.
     */
    public static OrderStateGetResponseDto create(Order order) {
        return new OrderStateGetResponseDto(
                order.getCode(),
                order.getStateType()
        );
    }
}