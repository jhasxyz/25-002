package app.orbit.core.global.security.jwt.repository;

import app.orbit.core.global.db.redis.client.RedisClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import java.util.Date;
import java.util.Objects;

/**
 * 토큰 인증과 관련된 값의 DB 조작을 처리한다.
 * - 로그인 -> at: 생성 / art: 삭제, 생성, 캐싱
 * - 로그아웃 -> at: 캐싱 / art: 삭제
 * - 액세스 토큰 재발급 -> at: 생성 / art: 삭제, 생성, 캐싱
 */
@Slf4j
@Repository
@RequiredArgsConstructor
public class JwtAuthenticationRepository {
    private final RedisClient redisClient;
    private final String ACCESS_TOKEN_REDIS_KEY = "user:accessToken:%d"; // user:accessToken:{userId} = {token}
    private final String ACCESS_RESET_TOKEN_REDIS_KEY = "user:accessResetToken:%d"; // user:accessResetToken:{userId} = {token}

    /**
     * 액세스 토큰을 가져온다.
     */
    public String getAccessToken(Long userId) {
        String key = String.format(ACCESS_TOKEN_REDIS_KEY, userId);

        return redisClient.get(key);
    }

    /**
     * 액세스 리셋 토큰을 가져온다.
     */
    public String getAccessResetToken(Long userId) {
        String key = String.format(ACCESS_RESET_TOKEN_REDIS_KEY, userId);

        return redisClient.get(key);
    }

    /**
     * 액세스 토큰을 캐싱한다.
     * - 현재 시간 이후에 유효한 값만 캐싱한다.
     * - NX 옵션을 사용하지 않으므로 기존 값은 지워진다.
     */
    public void setAccessToken(Long userId, String token, Date tokenExpiry) {
        String key = String.format(ACCESS_TOKEN_REDIS_KEY, userId);

        if (tokenExpiry.after(new Date())) {
            redisClient.set(key, token, tokenExpiry.getTime());
        }
    }

    /**
     * 액세스 리셋 토큰을 캐싱한다.
     * - 현재 시간 이후에 유효한 값만 캐싱한다.
     * - NX 옵션을 사용하지 않으므로 기존 값은 지워진다.
     */
    public void setAccessResetToken(Long userId, String token, Date tokenExpiry) {
        String key = String.format(ACCESS_RESET_TOKEN_REDIS_KEY, userId);

        if (tokenExpiry.after(new Date())) {
            redisClient.set(key, token, tokenExpiry.getTime());
        }
    }

    /**
     * 캐싱된 액세스 토큰을 삭제한다.
     */
    public void unsetAccessToken(Long userId) {
        String key = String.format(ACCESS_TOKEN_REDIS_KEY, userId);

        if (!Objects.isNull(redisClient.get(key))) {
            redisClient.delete(key);
        }
    }

    /**
     * 캐싱된 액세스 리셋 토큰을 삭제한다.
     */
    public void unsetAccessResetToken(Long userId) {
        String key = String.format(ACCESS_RESET_TOKEN_REDIS_KEY, userId);

        if (!Objects.isNull(redisClient.get(key))) {
            redisClient.delete(key);
        }
    }
}