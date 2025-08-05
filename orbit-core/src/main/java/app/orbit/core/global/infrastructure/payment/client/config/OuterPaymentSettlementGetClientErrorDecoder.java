package app.orbit.core.global.infrastructure.payment.client.config;

import app.orbit.core.global.infrastructure.OpenFeignClientErrorDecoder;
import app.orbit.core.global.infrastructure.payment.exception.OuterPaymentException;
import app.orbit.core.global.infrastructure.payment.exception.type.OuterPaymentExceptionResultType;
import feign.FeignException;
import feign.Response;
import feign.RetryableException;
import feign.codec.ErrorDecoder;
import lombok.extern.slf4j.Slf4j;

/**
 * 결제 정산 조회 실패 시, 오류 데이터를 서버에서 사용할 수 있도록 변환한다.
 */
@Slf4j
public class OuterPaymentSettlementGetClientErrorDecoder implements ErrorDecoder, OpenFeignClientErrorDecoder {

    @Override
    public Exception decode(String methodKey, Response response) {
        FeignException feignException = feign.FeignException.errorStatus(methodKey, response);

        if (this.isRetry(response)) {
            throw new RetryableException(response.status(), feignException.getMessage(), response.request().httpMethod(), feignException.getCause(), (Long) null, response.request());
        }

        // OuterPaymentErrorDto outerPaymentErrorDto = OuterPaymentErrorDto.create(response);
        // return throw new OuterServerException(outerPaymentErrorDto.code(), outerPaymentErrorDto.message(), response.status());
        return new OuterPaymentException(OuterPaymentExceptionResultType.OUTER_PAYMENT_SERVER_ERROR);
    }

    @Override
    public Boolean isRetry(Response response) {
        return false;
        // return HttpStatus.valueOf(response.status()).is5xxServerError();
    }
}