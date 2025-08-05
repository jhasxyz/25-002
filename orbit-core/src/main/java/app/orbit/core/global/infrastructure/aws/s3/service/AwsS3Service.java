package app.orbit.core.global.infrastructure.aws.s3.service;

import app.orbit.core.global.infrastructure.aws.s3.payload.FileType;
import java.io.ByteArrayOutputStream;

public interface AwsS3Service {

    /**
     * 파트너 이미지 파일을 업로드한다.
     */
    void uploadPartnerImageFile(
        Long partnerId,
        FileType fileType
    );

    /**
     * 상품 그룹 이미지 파일을 업로드한다.
     */
    void uploadProductGroupImageFile(
        Long productGroupId,
        FileType fileType
    );

    /**
     * 정산 문서 파일을 업로드한다.
     */
    void uploadSettlementPortableDocumentFormatFile(
        Long productGroupId,
        ByteArrayOutputStream outputStream
    );

    /**
     * 정산 주문 문서 파일을 업로드한다.
     */
    void uploadSettlementOrderExcelSheetDocumentFormatFile(
        Long productGroupId,
        ByteArrayOutputStream outputStream
    );

    /**
     * 정산 문서 파일을 다운로드한다.
     */
    byte[] downloadSettlementPortableDocumentFormatFile(
        Long productGroupId
    );

    /**
     * 정산 주문 문서 파일을 다운로드한다.
     */
    byte[] downloadSettlementOrderExcelSheetDocumentFormatFile(
        Long productGroupId
    );
}