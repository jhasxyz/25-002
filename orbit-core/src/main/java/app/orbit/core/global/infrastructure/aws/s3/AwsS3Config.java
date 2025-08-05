package app.orbit.core.global.infrastructure.aws.s3;

import app.orbit.core.global.infrastructure.aws.AwsConfigProperty;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class AwsS3Config {
    private final AwsConfigProperty property;

    @Bean
    public S3Client awsS3Client() {
        AwsCredentials awsCredentials = AwsBasicCredentials.create(property.accessKey(), property.secretKey());

        return S3Client.builder()
                .credentialsProvider(StaticCredentialsProvider.create(awsCredentials))
                .region(Region.of(property.s3().bucketRegion()))
                .build();
    }

    @Bean
    public S3Presigner awsS3Presigner() {
        AwsCredentials awsCredentials = AwsBasicCredentials.create(property.accessKey(), property.secretKey());

        return S3Presigner.builder()
                .credentialsProvider(StaticCredentialsProvider.create(awsCredentials))
                .region(Region.of(property.s3().openBucketRegion()))
                .build();
    }
}