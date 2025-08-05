package app.orbit.core.global.infrastructure.aws.s3.service.handler;

import app.orbit.core.global.infrastructure.aws.AwsConfigProperty;
import app.orbit.core.global.infrastructure.aws.s3.payload.FileType;
import app.orbit.core.global.infrastructure.aws.s3.payload.FileUploadDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest;
import software.amazon.awssdk.services.s3.presigner.model.PresignedGetObjectRequest;
import software.amazon.awssdk.services.s3.presigner.model.PresignedPutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest;
import java.time.Duration;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class AwsS3PreSignedHandler {
    private final S3Presigner awsS3Presigner;
    private final AwsConfigProperty awsConfigProperty;

    public FileUploadDto uploadUserImage(Long userId, FileType fileType) {
        String fileExtension = fileType.getContent();
        String fileName = String.format("%s/user/%s/%s.%s", awsConfigProperty.s3().baseUrl(), userId, UUID.randomUUID(), fileExtension);

        return new FileUploadDto(fileName, this.createPresignedUrl(fileName, fileType.getContentType()));
    }

    public FileUploadDto uploadPartnerImage(Long partnerId, FileType fileType) {
        String fileExtension = fileType.getContent();
        String fileName = String.format("%s/partner/%s/%s.%s", awsConfigProperty.s3().baseUrl(), partnerId, UUID.randomUUID(), fileExtension);

        return new FileUploadDto(fileName, this.createPresignedUrl(fileName, fileType.getContentType()));
    }

    public FileUploadDto uploadProductGroupImage(Long productGroupId, FileType fileType) {
        String fileExtension = fileType.getContent();
        String fileName = String.format("%s/product-group/%s/%s.%s", awsConfigProperty.s3().baseUrl(), productGroupId, UUID.randomUUID(), fileExtension);

        return new FileUploadDto(fileName, this.createPresignedUrl(fileName, fileType.getContentType()));
    }
    
    /**
     * 이미지 업로드를 위한 Presigned URL을 생성한다.
     */
    public String createPresignedUrl(String fileName, String contentType) {
        PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(awsConfigProperty.s3().openBucketName())
                .key(fileName)
                .contentType(contentType)
                .build();

        PutObjectPresignRequest putObjectPresignRequest = PutObjectPresignRequest.builder()
                .signatureDuration(Duration.ofMinutes(5)) // 생성한 URL은 5분 동안 접근이 허용된다.
                .putObjectRequest(putObjectRequest)
                .build();

        PresignedPutObjectRequest presignedPutObjectRequest = awsS3Presigner.presignPutObject(putObjectPresignRequest);

        awsS3Presigner.close();

        return presignedPutObjectRequest.url().toString();
    }

    /**
     * 이미지 조회를 위한 Presigned URL을 생성한다.
     */
    public String createPresignedUrl(String filename) {
        if (filename == null || filename.isEmpty()) {
            return null;
        }

        GetObjectRequest getObjectRequest = GetObjectRequest.builder()
                .bucket(awsConfigProperty.s3().openBucketName())
                .key(filename)
                .build();

        GetObjectPresignRequest getObjectPresignRequest = GetObjectPresignRequest.builder()
                .signatureDuration(Duration.ofMinutes(5)) // 생성한 URL은 5분 동안 접근이 허용된다.
                .getObjectRequest(getObjectRequest)
                .build();

        PresignedGetObjectRequest presignedGetObjectRequest = awsS3Presigner.presignGetObject(getObjectPresignRequest);

        awsS3Presigner.close();

        return presignedGetObjectRequest.url().toString();
    }
}