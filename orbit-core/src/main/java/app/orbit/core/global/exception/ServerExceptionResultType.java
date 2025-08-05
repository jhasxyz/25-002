package app.orbit.core.global.exception;

public interface ServerExceptionResultType {

    /**
     * 예외 코드 값을 가져온다.
     */
    String getCode();

    /**
     * 예외 메시지 값을 가져온다.
     */
    String getMessage();

    /**
     * 예외 설명 값을 가져온다.
     */
    String getDescription() throws NoSuchFieldException;

    /**
     * 예외 상태 값을 가져온다.
     */
    Integer getStatus();
}