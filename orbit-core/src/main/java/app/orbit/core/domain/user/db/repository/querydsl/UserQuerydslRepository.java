package app.orbit.core.domain.user.db.repository.querydsl;

import app.orbit.core.domain.user.db.entity.User;
import java.util.Optional;

/**
 * 회원 쿼리 인터페이스
 */
public interface UserQuerydslRepository {

    /**
     * 회원을 확인한다.
     */
    Boolean getUserExistenceByUserName(
        String userName
    );

    /**
     * 회원을 확인한다.
     */
    Boolean getUserExistenceByUserProfileEmail(
        String userProfileEmail
    );

    /**
     * 회원을 확인한다.
     */
    Boolean getUserExistenceByUserProfilePhoneNumber(
        String userProfilePhoneNumber
    );

    /**
     * 회원을 조회한다.
     */
    Optional<User> getUserByUserId(
        Long userId
    );

    /**
     * 회원을 조회한다.
     */
    Optional<User> getUserByUserName(
        String userName
    );

    /**
     * 회원을 조회한다.
     */
    Optional<User> getUserByUserProfileEmail(
        String userProfileEmail
    );
}