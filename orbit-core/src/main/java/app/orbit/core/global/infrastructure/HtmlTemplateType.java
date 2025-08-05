package app.orbit.core.global.infrastructure;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * HTML 템플릿 유형
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum HtmlTemplateType {
    USER_CREATE_MAIL("USER_CREATE_MAIL", "page/userCreateMail"),

    PARTNER_CREATE_MAIL("PARTNER_CREATE_MAIL", "page/partnerCreateMail"),

    PARTNER_USER_CREATE_MAIL("PARTNER_USER_CREATE_MAIL", "page/partnerUserCreateMail"),

    PRODUCT_GROUP_EXPIRE_MAIL("PRODUCT_GROUP_EXPIRY_MAIL", "page/productGroupExpireMail"),

    SETTLEMENT_MAIL("SETTLEMENT_MAIL", "page/settlementMail"),

    SETTLEMENT_DOCUMENT_FILE("SETTLEMENT_DOCUMENT_FILE", "page/settlementDocumentFile"),

    ORDER_COMPLETE_MAIL("ORDER_COMPLETE_MAIL", "page/orderCompleteMail"),

    ORDER_CANCEL_MAIL("ORDER_CANCEL_MAIL", "page/orderCancelMail");

    private final String code;
    private final String content;
}