package app.orbit.core.domain.user.db;

import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.repository.UserQuery;
import app.orbit.core.domain.user.exception.UserException;
import app.orbit.core.domain.user.exception.type.UserExceptionResultType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 회원 유효성 검증 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class UserValidator {
    private final UserQuery userQuery;

    /**
     * 회원 생성을 검증한다.
     */
    public void validateUserCreate(User user) {
        // 회원 조건을 검증한다. [회원 이름]
        this.validateUserNameNotUsed(user);
        // 회원 조건을 검증한다. [회원 프로필 이메일]
        this.validateUserProfileEmailNotUsed(user);
        // 회원 조건을 검증한다. [회원 프로필 전화 번호]
        this.validateUserProfilePhoneNumberNotUsed(user);
    }

    /**
     * 회원 조건을 검증한다.
     * - 이미 사용 중인 이름은 사용할 수 없다.
     */
    public void validateUserNameNotUsed(User user) {
        if (userQuery.queryGetUserExistenceByUserName(user.getName())) {
            throw new UserException(UserExceptionResultType.USER_ALREADY_EXISTED);
        }
    }

    /**
     * 회원 조건을 검증한다.
     * - 이미 사용 중인 프로필 이메일은 사용할 수 없다.
     */
    public void validateUserProfileEmailNotUsed(User user) {
        if (userQuery.queryGetUserExistenceByUserProfileEmail(user.getProfile().getEmail())) {
            throw new UserException(UserExceptionResultType.USER_ALREADY_EXISTED);
        }
    }

    /**
     * 회원 조건을 검증한다.
     * - 이미 사용 중인 전화 번호는 사용할 수 없다.
     */
    public void validateUserProfilePhoneNumberNotUsed(User user) {
        if (userQuery.queryGetUserExistenceByUserProfilePhoneNumber(user.getProfile().getPhone().getNumber())) {
            throw new UserException(UserExceptionResultType.USER_ALREADY_EXISTED);
        }
    }
}