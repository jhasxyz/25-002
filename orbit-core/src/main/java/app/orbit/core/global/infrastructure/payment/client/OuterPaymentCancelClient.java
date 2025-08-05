package app.orbit.core.global.infrastructure.payment.client;

import app.orbit.core.global.infrastructure.payment.client.config.OuterPaymentCancelClientConfig;
import app.orbit.core.global.infrastructure.payment.payload.request.OuterPaymentCancelRequestDto;
import app.orbit.core.global.infrastructure.payment.payload.response.OuterPaymentResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

/**
 * 결제 취소 [<a href="https://docs.tosspayments.com/reference#결제-취소">토스페이 API</a>]
 */
@FeignClient(
    url = "${app.toss-payment.url}",
    name = "outerPaymentCancelClient",
    configuration = {OuterPaymentCancelClientConfig.class}
)
public interface OuterPaymentCancelClient {

    /**
     * 결제를 취소한다.
     */
    @PostMapping(value = {"/v1/payments/{paymentKey}/cancel"}, consumes = MediaType.APPLICATION_JSON_VALUE)
    OuterPaymentResponseDto execute(
        @RequestHeader(required = true, value = "Idempotency-Key") String idempotencyKey,
        @PathVariable(required = true, value = "paymentKey") String paymentKey,
        @RequestBody(required = true) OuterPaymentCancelRequestDto outerPaymentDto
    );
}