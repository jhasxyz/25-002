package app.orbit.core.global.infrastructure.payment;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(value = "app.toss-payment")
public record OuterPaymentConfigProperty(
    String url,
    String mid,
    String secretKey
) {
    // ...
}