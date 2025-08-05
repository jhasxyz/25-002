package app.orbit.core.global.api.type;

import app.orbit.core.global.api.ServerResultType;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum GlobalServerResultType implements ServerResultType {
    SUCCESS("", "", HttpStatus.OK),
    ;

    /**
     * 서버 응답 코드
     */
    private final String code;

    /**
     * 서버 응답 메시지
     */
    private final String message;

    /**
     * 서버 응답 상태 코드
     */
    private final HttpStatus status;
}