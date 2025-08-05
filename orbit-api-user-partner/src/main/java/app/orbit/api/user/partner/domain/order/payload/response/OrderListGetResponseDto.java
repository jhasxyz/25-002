package app.orbit.api.user.partner.domain.order.payload.response;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.entity.type.OrderStateType;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 주문 상세 목록 조회 응답
 * @param code 주문 코드
 * @param name 주문 이름
 * @param number 주문 번호
 * @param payDateTime 주문 결제 시점
 * @param payCancelDateTime 주문 결제 취소 시점
 * @param stateType 주문 상태 유형
 * @param user 회원
 * @param orderPayment 주문 결제
 * @param orderPaymentRefund 주문 결제 환불
 */
public record OrderListGetResponseDto(
    String code,
    String name,
    String number,
    LocalDateTime payDateTime,
    LocalDateTime payCancelDateTime,
    OrderStateType stateType,
    UserDto user,
    OrderPaymentDto orderPayment,
    OrderPaymentRefundDto orderPaymentRefund
) implements ServerResponsePayload, Serializable {

    public static OrderListGetResponseDto create(Order order) {
        return null;
    }

    /**
     * 회원
     * @param id 회원 ID
     * @param profileName 회원 프로필 이름
     * @param profileEmail 회원 프로필 이메일
     * @param profilePhoneNumber 회원 프로필 전화 번호
     */
    public record UserDto(
        Long id,
        String profileName,
        String profileEmail,
        String profilePhoneNumber
    ) implements ServerResponsePayload, Serializable {

        public static UserDto create(User user) {
            return new UserDto(
                    user.getId(),
                    user.getProfile().getName(),
                    user.getProfile().getEmail(),
                    user.getProfile().getPhone().getNumber()
            );
        }
    }

    /**
     * 주문 결제
     */
    public record OrderPaymentDto(
        // ...
    ) implements ServerResponsePayload, Serializable {
        // ...
    }

    /**
     * 주문 결제 환불
     */
    public record OrderPaymentRefundDto(
        // ...
    ) implements ServerResponsePayload, Serializable {
        // ...
    }
}