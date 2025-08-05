package app.orbit.core.global.infrastructure;

import feign.Response;

public interface OpenFeignClientErrorDecoder {

    /**
     * HTTP 요청 실패 시, 재시도 여부를 결정한다.
     * - ErrorDecoder.decode() 메소드를 오버라이드할 때 해당 메소드를 포함해서 사용해야 한다.
     */
    Boolean isRetry(
        Response response
    );
}