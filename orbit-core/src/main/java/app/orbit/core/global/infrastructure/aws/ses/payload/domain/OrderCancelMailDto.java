package app.orbit.core.global.infrastructure.aws.ses.payload.domain;

import app.orbit.core.domain.order.db.entity.type.OrderStateType;
import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;

public record OrderCancelMailDto(
    UserDto user,
    OrderDto order
) implements ServerPayload, Serializable {

    public static OrderCancelMailDto create(String userName, String userProfileName, String userProfileEmail, String orderName, String orderNumber, OrderStateType orderStateType) {
        return new OrderCancelMailDto(
                UserDto.create(userName, userProfileName, userProfileEmail),
                OrderDto.create(orderName, orderNumber, orderStateType)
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
        OrderStateType stateType
    ) implements ServerPayload, Serializable {

        public static OrderDto create(String name, String number, OrderStateType stateType) {
            return new OrderDto(name, number, stateType);
        }
    }
}