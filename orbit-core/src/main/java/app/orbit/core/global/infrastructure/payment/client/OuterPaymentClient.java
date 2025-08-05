package app.orbit.core.global.infrastructure.payment.client;

import app.orbit.core.global.infrastructure.payment.client.config.OuterPaymentClientConfig;
import app.orbit.core.global.infrastructure.payment.payload.request.OuterPaymentRequestDto;
import app.orbit.core.global.infrastructure.payment.payload.response.OuterPaymentResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 결제 승인 [<a href="https://docs.tosspayments.com/reference#결제-승인">토스페이 API</a>]
 */
@FeignClient(
    url = "${app.toss-payment.url}",
    name = "outerPaymentClient",
    configuration = {OuterPaymentClientConfig.class}
)
public interface OuterPaymentClient {

    /**
     * 결제를 승인한다.
     */
    @PostMapping(value = {"/v1/payments/confirm"}, consumes = MediaType.APPLICATION_JSON_VALUE)
    OuterPaymentResponseDto execute(
        @RequestBody(required = true) OuterPaymentRequestDto outerPaymentDto
    );
}