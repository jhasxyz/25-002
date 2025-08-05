package app.orbit.core.domain.user.service;

import app.orbit.core.domain.user.db.entity.User;

/**
 * 회원 서비스 인터페이스
 */
public interface UserService {

    /**
     * 회원을 생성한다. [+ RedissonLock]
     */
    User createUser(
        User user
    );

    /**
     * 회원을 삭제한다. [+ RedissonLock]
     */
    User deleteUser(
        Long userId
    );
}