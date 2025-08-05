package app.orbit.core.global.infrastructure.aws.s3.service.handler;

import app.orbit.core.global.infrastructure.aws.AwsConfigProperty;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.core.ResponseBytes;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.core.sync.ResponseTransformer;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

@Slf4j
@Component
@RequiredArgsConstructor
public class AwsS3Handler {
    private final S3Client awsS3Client;
    private final AwsConfigProperty awsConfigProperty;

    /**
     * 정산 문서 파일(PDF)을 업로드한다.
     */
    public String uploadSettlementDocumentFile(Long productGroupId, ByteArrayOutputStream outputStream) {
        return this.uploadToS3(outputStream, this.getSettlementDocumentKey(productGroupId), "application/pdf");
    }

    /**
     * 정산 주문 문서 파일(Excel)을 업로드한다.
     */
    public String uploadSettlementOrderDocumentFile(Long productGroupId, ByteArrayOutputStream outputStream) {
        return this.uploadToS3(outputStream, this.getSettlementOrderDocumentKey(productGroupId), "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    }

    /**
     * 정산 문서 파일(PDF)을 다운로드한다.
     */
    public byte[] downloadSettlementDocumentFile(Long productGroupId) {
        return this.downloadFromS3(this.getSettlementDocumentKey(productGroupId));
    }

    /**
     * 정산 주문 문서 파일(Excel)을 다운로드한다.
     */
    public byte[] downloadSettlementOrderDocumentFile(Long productGroupId) {
        return this.downloadFromS3(this.getSettlementOrderDocumentKey(productGroupId));
    }

    /**
     * [완성] 파일을 업로드한다.
     */
    private String uploadToS3(ByteArrayOutputStream outputStream, String key, String contentType) {
        byte[] bytes = outputStream.toByteArray();
        InputStream inputStream = new ByteArrayInputStream(bytes);

        PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(awsConfigProperty.s3().bucketName())
                .key(key)
                .contentType(contentType)
                .contentLength((long) bytes.length)
                .build();

        awsS3Client.putObject(putObjectRequest, RequestBody.fromInputStream(inputStream, bytes.length));

        return key;
    }

    /**
     * [완성] 파일을 다운로드한다.
     */
    private byte[] downloadFromS3(String key) {
        GetObjectRequest getObjectRequest = GetObjectRequest.builder()
                .bucket(awsConfigProperty.s3().bucketName())
                .key(key)
                .build();

        ResponseBytes<GetObjectResponse> responseBytes = awsS3Client.getObject(getObjectRequest, ResponseTransformer.toBytes());

        return responseBytes.asByteArray();
    }

    private String getSettlementDocumentKey(Long productGroupId) {
        return String.format("product-group/%s/settlement.pdf", productGroupId);
    }

    private String getSettlementOrderDocumentKey(Long productGroupId) {
        return String.format("product-group/%s/settlementOrder.xlsx", productGroupId);
    }
}