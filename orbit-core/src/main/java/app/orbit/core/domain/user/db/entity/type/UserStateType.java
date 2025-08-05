package app.orbit.core.domain.user.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 회원 상태 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum UserStateType {

    /**
     * 회원 가입
     */
    SIGN_UP("SIGN_UP", "회원 가입"),

    /**
     * 회원 가입 준비
     */
    SIGN_UP_READY("SIGN_UP_READY", "회원 가입 준비"),

    /**
     * 회원 탈퇴
     */
    DELETED("DELETED", "회원 탈퇴");

    private final String code;
    private final String content;

    public Boolean isSignUp() {
        return this == SIGN_UP;
    }

    public Boolean isSignUpReady() {
        return this == SIGN_UP_READY;
    }

    public Boolean isDeleted() {
        return this == DELETED;
    }

    public Boolean is(UserStateType type) {
        return this == type;
    }
}