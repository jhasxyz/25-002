package app.orbit.core.global.infrastructure.aws.ses.payload;

import app.orbit.core.global.infrastructure.HtmlTemplateType;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum MailType {

    SETTLEMENT_MAIL("SETTLEMENT_MAIL", "", "[ORBIT] 정산 알림", HtmlTemplateType.SETTLEMENT_MAIL.getContent()),

    USER_CREATE_MAIL("USER_CREATE_MAIL", "", "[ORBIT] 회원 가입 알림", HtmlTemplateType.USER_CREATE_MAIL.getContent()),

    PARTNER_CREATE_MAIL("PARTNER_CREATE_MAIL", "", "[ORBIT] 파트너 가입 알림", HtmlTemplateType.PARTNER_CREATE_MAIL.getContent()),

    PARTNER_USER_CREATE_MAIL("PARTNER_USER_CREATE_MAIL", "", "[ORBIT] 파트너 회원 가입 알림", HtmlTemplateType.PARTNER_USER_CREATE_MAIL.getContent()),

    PRODUCT_GROUP_EXPIRE_MAIL("PRODUCT_GROUP_EXPIRE_MAIL", "", "[ORBIT] 상품 그룹 만료 알림", HtmlTemplateType.PRODUCT_GROUP_EXPIRE_MAIL.getContent()),

    ORDER_COMPLETE_MAIL("ORDER_COMPLETE_MAIL", "", "[ORBIT] 주문 완료 알림", HtmlTemplateType.ORDER_COMPLETE_MAIL.getContent()),

    ORDER_CANCEL_MAIL("ORDER_CANCEL_MAIL", "", "[ORBIT] 주문 취소 알림", HtmlTemplateType.ORDER_CANCEL_MAIL.getContent());

    private final String code;
    private final String content;
    private final String mailTitle;
    private final String mailTemplate;
}