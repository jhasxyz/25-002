package app.orbit.core.global.infrastructure.payment.payload.error;

import app.orbit.core.global.dto.response.ServerResponsePayload;
import app.orbit.core.global.infrastructure.payment.exception.OuterPaymentException;
import app.orbit.core.global.infrastructure.payment.exception.type.OuterPaymentExceptionResultType;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Response;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;

/**
 * 외부 결제 오류
 * <a href="https://docs.tosspayments.com/reference/error-codes">토스페이 API</a>
 * @param code 오류 코드
 * @param message 오류 메시지
 */
public record OuterPaymentErrorDto(
    String code,
    String message
) implements ServerResponsePayload, Serializable {

    public static OuterPaymentErrorDto create(Response response) {
        try (InputStream inputStream = response.body().asInputStream()) {
            return new ObjectMapper().readValue(inputStream, OuterPaymentErrorDto.class);
        } catch (IOException e) {
            throw new OuterPaymentException(OuterPaymentExceptionResultType.OUTER_PAYMENT_SERVER_DATA_ERROR);
        }
    }
}