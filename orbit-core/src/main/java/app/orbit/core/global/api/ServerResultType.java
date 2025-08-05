package app.orbit.core.global.api;

import org.springframework.http.HttpStatus;

public interface ServerResultType {

    /**
     * 서버 응답 코드
     */
    String getCode(
        // ...
    );

    /**
     * 서버 응답 메시지
     */
    String getMessage(
        // ...
    );

    /**
     * 서버 응답 상태 코드
     */
    HttpStatus getStatus(
        // ...
    );
}