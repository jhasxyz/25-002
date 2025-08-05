package app.orbit.core.global.infrastructure.aws.ses;

import app.orbit.core.global.infrastructure.aws.AwsConfigProperty;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.ses.SesClient;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class AwsSesConfig {
    private final AwsConfigProperty awsConfigProperty;

    @Bean
    public SesClient awsSesClient() {
        AwsCredentials awsCredentials = AwsBasicCredentials.create(awsConfigProperty.accessKey(), awsConfigProperty.secretKey());

        return SesClient.builder()
                .credentialsProvider(StaticCredentialsProvider.create(awsCredentials))
                .region(Region.of(awsConfigProperty.ses().region()))
                .build();
    }
}