package app.orbit.core.global.exception.type;

import app.orbit.core.global.exception.ServerExceptionResultType;
import app.orbit.core.global.exception.meta.ServerExceptionDocsDescription;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import java.lang.reflect.Field;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum GlobalServerExceptionResultType implements ServerExceptionResultType {

    @ServerExceptionDocsDescription(value = "")
    PHONE_NUMBER_FORMAT_NOT_VALID("", "전화 번호 형식이 잘못되었습니다.", 400),

    @ServerExceptionDocsDescription("")
    TOKEN_NOT_VALID("", "", 401),

    @ServerExceptionDocsDescription(value = "")
    SECURITY_CONTEXT_NOT_FOUND("", "", 500);

    private final String code;
    private final String message;
    private final Integer status;

    @Override
    public String getDescription() throws NoSuchFieldException {
        Field field = this.getClass().getField(this.name());
        ServerExceptionDocsDescription annotation = field.getAnnotation(ServerExceptionDocsDescription.class);

        return (annotation != null) ? annotation.value() : this.message;
    }
}