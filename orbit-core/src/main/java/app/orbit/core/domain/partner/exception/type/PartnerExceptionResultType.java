package app.orbit.core.domain.partner.exception.type;

import app.orbit.core.global.exception.ServerExceptionResultType;
import app.orbit.core.global.exception.meta.ServerExceptionDocsDescription;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 파트너 관련 예외 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum PartnerExceptionResultType implements ServerExceptionResultType {

    @ServerExceptionDocsDescription(value = "")
    USER_NOT_PARTNER_USER_MEMBERSHIP("", "파트너 회원이 아닌 회원입니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    USER_NOT_PARTNER_USER_ROLE("", "파트너 회원 권한이 없는 회원입니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    USER_NOT_PARTNER_USER_ROLE_MEMBER("", "파트너 회원 권한(멤버)이 없는 회원입니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    USER_NOT_PARTNER_USER_ROLE_MASTER("", "파트너 회원 권한(마스터)이 없는 회원입니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PARTNER_USER_ROLE_MASTER_NOT_CHANGEABLE("", "파트너 회원 권한(마스터)은 수정할 수 없습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PARTNER_NOT_EXISTED("", "파트너를 찾을 수 없습니다.", 404),

    @ServerExceptionDocsDescription(value = "")
    PARTNER_USER_NOT_EXISTED("", "파트너 회원을 찾을 수 없습니다.", 404),

    @ServerExceptionDocsDescription(value = "")
    PARTNER_ALREADY_EXISTED("", "이미 등록된 파트너입니다.", 409),

    @ServerExceptionDocsDescription(value = "")
    PARTNER_USER_ALREADY_EXISTED("", "이미 등록된 파트너 회원입니다.", 409);

    private final String code;
    private final String message;
    private final Integer status;

    @Override
    public String getDescription() throws NoSuchFieldException {
        return "";
    }
}