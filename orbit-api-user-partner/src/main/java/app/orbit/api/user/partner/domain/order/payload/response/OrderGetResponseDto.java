package app.orbit.api.user.partner.domain.order.payload.response;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * 주문 상세 조회 응답
 * @param code 주문 코드
 * @param name 주문 이름
 * @param number 주문 번호
 */
public record OrderGetResponseDto(
    String code,
    String name,
    String number,
    UserDto user,
    OrderPaymentDto orderPayment,
    OrderPaymentRefundDto orderPaymentRefund,
    OrderProductGroupDto orderProductGroup,
    List<OrderProductDto> orderProducts
) implements ServerResponsePayload, Serializable {

    public static OrderGetResponseDto create(Order order) {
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
        String payment
    ) implements ServerResponsePayload, Serializable {
        // ...
    }

    /**
     * 주문 결제 환불
     * @param isRefundable 주문 결제 환불 가능 여부
     */
    public record OrderPaymentRefundDto(
        Boolean isRefundable,
        LocalDate refundableDate
    ) implements ServerResponsePayload, Serializable {

        public static OrderPaymentRefundDto create(Order order) {
            return new OrderPaymentRefundDto(
                    order.isRefundable(),
                    order.getRefundableDate()
            );
        }
    }

    public record OrderProductGroupDto(
        // ...
    ) implements ServerResponsePayload, Serializable {
        // ...
    }

    public record OrderProductDto(
            // ...
    ) implements ServerResponsePayload, Serializable {
        // ...
    }
}