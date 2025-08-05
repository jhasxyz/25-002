package app.orbit.api.user.domain.order.payload.response;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.product.db.entity.type.ProductSaleType;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;

/**
 * 주문 생성 응답
 * @param code 주문 코드
 * @param name 주문 이름
 * @param payerName 결제자 이름
 * @param payerEmail 결제자 이메일
 * @param paymentAmount 결제 금액
 * @param isPaymentRequired 결제 필요 여부
 * @param saleType 상품 판매 유형
 */
public record OrderCreateResponseDto(
    String code,
    String name,
    String payerName,
    String payerEmail,
    Integer paymentAmount,
    Boolean isPaymentRequired,
    ProductSaleType saleType
) implements ServerResponsePayload, Serializable {

    /**
     * 주문 생성 응답을 생성한다.
     */
    public static OrderCreateResponseDto create(Order order) {
        return new OrderCreateResponseDto(
                order.getCode(),
                order.getName(),
                order.getUser().getProfile().getName(),
                order.getUser().getProfile().getEmail(),
                order.getPaymentPrice().intValue(),
                order.isPaymentRequired(),
                order.getOrderProduct().getProduct().getSaleType()
        );
    }
}