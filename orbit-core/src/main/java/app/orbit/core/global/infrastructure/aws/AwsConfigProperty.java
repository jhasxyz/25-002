package app.orbit.core.global.infrastructure.aws;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(value = "app.aws")
public record AwsConfigProperty(
    String accessKey,
    String secretKey,
    S3 s3,
    Ses ses
) {

    public record S3(
        String baseUrl,
        String bucketName,
        String bucketRegion,
        String openBucketName,
        String openBucketRegion
    ) {
        // ...
    }

    public record Ses(
        String region
    ) {
        // ...
    }
}