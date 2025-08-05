package app.orbit.core.global.infrastructure.aws.ses.payload;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum MailAttachmentType {

    /**
     * 정산 문서 파일 (PDF)
     */
    SETTLEMENT_DOCUMENT_PDF_FILE("SETTLEMENT_DOCUMENT_PDF_FILE", "정산내역서.pdf", "application/pdf"),

    /**
     * 정산 주문 문서 파일 (Excel)
     */
    SETTLEMENT_ORDER_DOCUMENT_EXCEL_FILE("SETTLEMENT_ORDER_DOCUMENT_EXCEL_FILE", "정산주문내역서.xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

    private final String code;
    private final String content;
    private final String contentType;
}