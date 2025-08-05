package app.orbit.core.global.infrastructure.payment;

import feign.auth.BasicAuthRequestInterceptor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class OuterPaymentOpenFeignClientHeaderConfig {
    private final OuterPaymentConfigProperty outerPaymentConfigProperty;

    /**
     * HTTP 요청에 공통 헤더를 지정한다.
     * - 토스페이 API는 Basic 인증 방식을 요구한다.
     */
    @Bean
    public BasicAuthRequestInterceptor basicAuthRequestInterceptor() {
        return new BasicAuthRequestInterceptor(outerPaymentConfigProperty.secretKey(), "");
    }
}