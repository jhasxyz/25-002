package app.orbit.core.global.infrastructure.aws.s3.service.logic;

import app.orbit.core.global.infrastructure.aws.s3.payload.FileType;
import app.orbit.core.global.infrastructure.aws.s3.service.AwsS3Service;
import app.orbit.core.global.infrastructure.aws.s3.service.handler.AwsS3Handler;
import app.orbit.core.global.infrastructure.aws.s3.service.handler.AwsS3PreSignedHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.io.ByteArrayOutputStream;

@Slf4j
@Service
@RequiredArgsConstructor
public class AwsS3ServiceLogic implements AwsS3Service {
    private final AwsS3Handler awsS3Handler;
    private final AwsS3PreSignedHandler awsS3PreSignedHandler;

    @Override
    public void uploadPartnerImageFile(Long partnerId, FileType fileType) {

    }

    @Override
    public void uploadProductGroupImageFile(Long productGroupId, FileType fileType) {

    }

    @Override
    public void uploadSettlementPortableDocumentFormatFile(Long productGroupId, ByteArrayOutputStream outputStream) {
        awsS3Handler.uploadSettlementDocumentFile(productGroupId, outputStream);
    }

    @Override
    public void uploadSettlementOrderExcelSheetDocumentFormatFile(Long productGroupId, ByteArrayOutputStream outputStream) {
        awsS3Handler.uploadSettlementOrderDocumentFile(productGroupId, outputStream);
    }

    @Override
    public byte[] downloadSettlementPortableDocumentFormatFile(Long productGroupId) {
        return awsS3Handler.downloadSettlementDocumentFile(productGroupId);
    }

    @Override
    public byte[] downloadSettlementOrderExcelSheetDocumentFormatFile(Long productGroupId) {
        return awsS3Handler.downloadSettlementOrderDocumentFile(productGroupId);
    }
}