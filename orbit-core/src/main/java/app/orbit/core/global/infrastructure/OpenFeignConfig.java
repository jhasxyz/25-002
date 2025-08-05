package app.orbit.core.global.infrastructure;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import feign.Client;
import feign.Retryer;
import feign.codec.Decoder;
import feign.jackson.JacksonDecoder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Open Feign 공통 설정을 위한 클래스
 */
@Slf4j
@Configuration
@EnableFeignClients(
    basePackages = {"app.orbit.core.global.infrastructure"},
    defaultConfiguration = {OpenFeignConfig.class}
)
public class OpenFeignConfig {

    @Bean
    public Decoder openFeignDecoder() {
        return new JacksonDecoder(this.openFeignObjectMapper());
    }

    @Bean
    public Client.Default openFeignClient() {
        return new Client.Default(null, null);
    }

    /**
     * 최대 3번까지 재시도한다. [재시도 간 최소 간격 = 1초, 재시도 간 최대 간격 = 3초, 	최대 시도 횟수 = 3번 (최초 요청 + 재시도 2번)]
     */
    @Bean
    public Retryer.Default openFeignRetryer() {
        return new Retryer.Default(1000L, 3000L, 3);
    }

    private ObjectMapper openFeignObjectMapper() {
        ObjectMapper objectMapper = new ObjectMapper();

        // java.time(LocalDate, LocalDateTime, LocalTime, ZonedDateTime 등) 클래스 직렬화/역직렬화 모듈
        objectMapper.registerModule(new JavaTimeModule());
        // [직렬화] java 객체에 있는 시간대 값을 "0000-00-00T00:00:00" 등의 포맷으로 변환한다.
        objectMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        // [역직렬화] json 값에 매핑되지 않는 java 객체 속성이 있을 경우 무시한다.
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        // [역직렬화] json 값에 있는 시간대 값을 시스템 시간대 조정 없이 java.time 객체에 매핑한다.
        objectMapper.configure(DeserializationFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE, false);

        return objectMapper;
    }
}