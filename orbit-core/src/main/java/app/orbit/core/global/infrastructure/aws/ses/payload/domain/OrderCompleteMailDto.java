package app.orbit.core.global.infrastructure.aws.ses.payload.domain;

import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;

public record OrderCompleteMailDto(
    UserDto user,
    OrderDto order
) implements ServerPayload, Serializable {

    public static OrderCompleteMailDto create(String userName, String userProfileName, String userProfileEmail, String orderName, String orderNumber, String orderPaymentGatewayMethod, Integer orderPaymentAmount, Integer orderPaymentProductAmount, Integer orderPaymentProductDiscountAmount) {
        return new OrderCompleteMailDto(
                UserDto.create(userName, userProfileName, userProfileEmail),
                OrderDto.create(orderName, orderNumber, orderPaymentGatewayMethod, orderPaymentAmount, orderPaymentProductAmount, orderPaymentProductDiscountAmount)
        );
    }

    public record UserDto(
        String name,
        String profileName,
        String profileEmail
    ) implements ServerPayload, Serializable {

        public static UserDto create(String name, String profileName, String profileEmail) {
            return new UserDto(name, profileName, profileEmail);
        }
    }

    public record OrderDto(
        String name,
        String number,
        String paymentMethod,
        Integer paymentAmount,
        Integer paymentProductAmount,
        Integer paymentProductDiscountAmount
    ) implements ServerPayload, Serializable {

        public static OrderDto create(String name, String number, String paymentMethod, Integer paymentAmount, Integer paymentProductAmount, Integer paymentProductDiscountAmount) {
            return new OrderDto(name, number, paymentMethod, paymentAmount, paymentProductAmount, paymentProductDiscountAmount);
        }
    }
}