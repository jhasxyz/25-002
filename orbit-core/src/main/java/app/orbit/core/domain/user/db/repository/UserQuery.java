package app.orbit.core.domain.user.db.repository;

import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.repository.query.UserQueryRepository;
import app.orbit.core.domain.user.exception.UserException;
import app.orbit.core.domain.user.exception.type.UserExceptionResultType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * 회원 쿼리 핸들러 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class UserQuery {
    private final UserQueryRepository userQueryRepository;

    /**
     * 회원을 저장한다.
     */
    @Transactional
    public User querySave(User user) {
        return userQueryRepository.save(user);
    }

    /**
     * 회원을 조회한다.
     */
    @Transactional(readOnly = true)
    public Boolean queryGetUserExistenceByUserName(String userName) {
        return userQueryRepository.getUserExistenceByUserName(userName);
    }

    /**
     * 회원을 조회한다.
     */
    @Transactional(readOnly = true)
    public Boolean queryGetUserExistenceByUserProfileEmail(String userProfileEmail) {
        return userQueryRepository.getUserExistenceByUserProfileEmail(userProfileEmail);
    }

    /**
     * 회원을 조회한다.
     */
    @Transactional(readOnly = true)
    public Boolean queryGetUserExistenceByUserProfilePhoneNumber(String userProfilePhoneNumber) {
        return userQueryRepository.getUserExistenceByUserProfilePhoneNumber(userProfilePhoneNumber);
    }

    /**
     * 회원을 조회한다.
     */
    @Transactional(readOnly = true)
    public User queryGetUserByUserId(Long userId) {
        return userQueryRepository.getUserByUserId(userId).orElseThrow(() -> new UserException(UserExceptionResultType.USER_NOT_EXISTED));
    }

    /**
     * 회원을 조회한다.
     */
    @Transactional(readOnly = true)
    public User queryGetUserByUserName(String userName) {
        return userQueryRepository.getUserByUserName(userName).orElseThrow(() -> new UserException(UserExceptionResultType.USER_NOT_EXISTED));
    }

    /**
     * 회원을 조회한다.
     */
    @Transactional(readOnly = true)
    public User queryGetUserByUserProfileEmail(String userProfileEmail) {
        return userQueryRepository.getUserByUserProfileEmail(userProfileEmail).orElseThrow(() -> new UserException(UserExceptionResultType.USER_NOT_EXISTED));
    }
}