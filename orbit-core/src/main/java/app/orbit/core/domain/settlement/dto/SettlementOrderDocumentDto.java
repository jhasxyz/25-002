package app.orbit.core.domain.settlement.dto;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.entity.type.OrderStateType;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 정산 주문 문서
 * @param order 주문
 * @param orderUser 주문 회원
 */
public record SettlementOrderDocumentDto(
    OrderDto order,
    OrderUserDto orderUser
) implements ServerPayload, Serializable {

    /**
     * 정산 주문 문서를 생성한다.
     */
    public static SettlementOrderDocumentDto create(Order order) {
        return new SettlementOrderDocumentDto(
                OrderDto.create(order),
                OrderUserDto.create(order.getUser())
        );
    }

    /**
     * 주문
     * @param name 주문 이름
     * @param number 주문 번호
     * @param paymentGatewayMethod 주문 결제 대행 방식
     * @param paymentGatewayProvider 주문 결제 대행 공급사
     * @param quantity 주문 수량
     * @param paymentAmount 주문 결제 금액
     * @param paymentProductAmount 주문 결제 상품 금액
     * @param paymentProductDiscountAmount 주문 결제 상품 할인 금액
     * @param stateType 주문 상태 유형
     * @param createDateTime 주문 생성 시점
     * @param payDateTime 주문 결제 시점
     * @param payCancelDateTime 주문 결제 취소 시점
     */
    public record OrderDto(
        String name,
        String number,
        String paymentGatewayMethod,
        String paymentGatewayProvider,
        Integer quantity,
        Integer paymentAmount,
        Integer paymentProductAmount,
        Integer paymentProductDiscountAmount,
        OrderStateType stateType,
        LocalDateTime createDateTime,
        LocalDateTime payDateTime,
        LocalDateTime payCancelDateTime
    ) implements ServerPayload, Serializable {

        /**
         * 주문을 생성한다.
         */
        public static OrderDto create(Order order) {
            return new OrderDto(
                    order.getName(),
                    order.getNumber(),
                    order.getPaymentGateway().getMethod(),
                    order.getPaymentGateway().getProvider(),
                    order.getProductQuantitySum(),
                    order.getPayment().getAmount().intValue(),
                    order.getPayment().getProductAmount().intValue(),
                    order.getPayment().getProductDiscountAmount().intValue(),
                    order.getStateType(),
                    order.getCreateDateTime(),
                    order.getPayDateTime(),
                    order.getPayCancelDateTime()
            );
        }
    }

    /**
     * 주문 회원
     * @param name 회원 이름
     * @param profileName 회원 프로필 이름
     * @param profileEmail 회원 프로필 이메일
     * @param profilePhoneNumber 회원 프로필 전화 번호
     */
    public record OrderUserDto(
        String name,
        String profileName,
        String profileEmail,
        String profilePhoneNumber
    ) implements ServerPayload, Serializable {

        /**
         * 주문 회원을 생성한다.
         */
        public static OrderUserDto create(User user) {
            return new OrderUserDto(
                    user.getName(),
                    user.getProfile().getName(),
                    user.getProfile().getEmail(),
                    user.getProfile().getPhone().getNumber()
            );
        }
    }
}