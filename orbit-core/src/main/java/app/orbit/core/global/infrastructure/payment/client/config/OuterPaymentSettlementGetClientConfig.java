package app.orbit.core.global.infrastructure.payment.client.config;

import app.orbit.core.global.infrastructure.payment.OuterPaymentOpenFeignClientHeaderConfig;
import feign.codec.ErrorDecoder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

/**
 * 정산 결제 조회 클라이언트(OuterPaymentSettlementGetClient)를 설정한다.
 */
@Slf4j
@Configuration
@Import(value = {OuterPaymentOpenFeignClientHeaderConfig.class, OuterPaymentSettlementGetClientErrorDecoder.class})
public class OuterPaymentSettlementGetClientConfig {

    /**
     * HTTP 요청 오류 시, 해당 디코더에서 처리한다.
     */
    @Bean
    // @ConditionalOnMissingBean(value = ErrorDecoder.class)
    public OuterPaymentSettlementGetClientErrorDecoder outerPaymentSettlementGetClientErrorDecoder() {
        return new OuterPaymentSettlementGetClientErrorDecoder();
    }
}