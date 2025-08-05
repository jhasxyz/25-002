package app.orbit.core.global.infrastructure.payment.exception.type;

import app.orbit.core.global.exception.ServerExceptionResultType;
import app.orbit.core.global.exception.meta.ServerExceptionDocsDescription;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum OuterPaymentExceptionResultType implements ServerExceptionResultType {

    @ServerExceptionDocsDescription(value = "")
    OUTER_PAYMENT_INVALID_REQUEST("", "", 400),

    @ServerExceptionDocsDescription(value = "")
    OUTER_PAYMENT_INVALID_AUTHENTICATION_REQUEST("", "", 401),

    @ServerExceptionDocsDescription(value = "")
    OUTER_PAYMENT_INVALID_AUTHORIZATION_REQUEST("", "", 403),

    @ServerExceptionDocsDescription(value = "")
    OUTER_PAYMENT_SERVER_ERROR("", "", 500),

    @ServerExceptionDocsDescription(value = "")
    OUTER_PAYMENT_SERVER_DATA_ERROR("", "", 500);

    private final String code;
    private final String message;
    private final Integer status;

    @Override
    public String getDescription() throws NoSuchFieldException {
        return "";
    }
}