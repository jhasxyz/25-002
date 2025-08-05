package app.orbit.api.user.domain.cart.payload.response;

import app.orbit.core.domain.cart.db.entity.Cart;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;

/**
 * 장바구니 경로 조회 응답
 * @param id 장바구니 ID
 */
public record CartPathGetResponseDto(
    Long id
) implements ServerResponsePayload, Serializable {

    /**
     * 장바구니 경로 조회 응답을 생성한다.
     */
    public static CartPathGetResponseDto create(Cart cart) {
        return new CartPathGetResponseDto(
                cart.getId()
        );
    }
}