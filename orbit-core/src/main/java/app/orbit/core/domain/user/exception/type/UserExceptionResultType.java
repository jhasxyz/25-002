package app.orbit.core.domain.user.exception.type;

import app.orbit.core.global.exception.ServerExceptionResultType;
import app.orbit.core.global.exception.meta.ServerExceptionDocsDescription;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 회원 관련 예외 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum UserExceptionResultType implements ServerExceptionResultType {

    @ServerExceptionDocsDescription(value = "")
    USER_ROLE_NOT_MASTER("", "", 403),

    @ServerExceptionDocsDescription(value = "")
    USER_ALREADY_DELETED("", "이미 삭제된 회원입니다.", 403),

    @ServerExceptionDocsDescription(value = "")
    USER_NOT_EXISTED("", "회원을 찾을 수 없습니다.", 404),

    @ServerExceptionDocsDescription(value = "")
    USER_ALREADY_EXISTED("", "이미 등록된 회원입니다.", 409);

    private final String code;
    private final String message;
    private final Integer status;

    @Override
    public String getDescription() throws NoSuchFieldException {
        return "";
    }
}