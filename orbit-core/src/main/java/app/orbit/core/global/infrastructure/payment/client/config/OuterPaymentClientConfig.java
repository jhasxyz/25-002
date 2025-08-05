package app.orbit.core.global.infrastructure.payment.client.config;

import app.orbit.core.global.infrastructure.payment.OuterPaymentOpenFeignClientHeaderConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

/**
 * 결제 승인 클라이언트(OuterPaymentConfirmClient)를 설정한다.
 */
@Slf4j
@Configuration
@Import(value = {OuterPaymentOpenFeignClientHeaderConfig.class, OuterPaymentClientErrorDecoder.class})
public class OuterPaymentClientConfig {

    /**
     * HTTP 요청 오류 시, 해당 디코더에서 처리한다.
     */
    @Bean
    // @ConditionalOnMissingBean(value = ErrorDecoder.class)
    public OuterPaymentClientErrorDecoder outerPaymentConfirmClientErrorDecoder() {
        return new OuterPaymentClientErrorDecoder();
    }
}