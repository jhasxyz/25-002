package app.orbit.api.user.domain.order.payload.request;

import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;

/**
 * 주문 생성 요청
 * @param cartId 장바구니 ID
 * @param couponId 쿠폰 ID
 */
public record OrderCreateRequestDto(
    Long cartId,
    Long couponId
) implements ServerRequestPayload, Serializable {

    public Boolean hasCoupon() {
        return this.couponId != null;
    }
}