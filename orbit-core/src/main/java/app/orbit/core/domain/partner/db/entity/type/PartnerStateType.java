package app.orbit.core.domain.partner.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 파트너 상태 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum PartnerStateType {

    /**
     * 파트너 가입
     */
    SIGN_UP("SIGN_UP", "파트너 가입"),

    /**
     * 파트너 가입 준비
     */
    SIGN_UP_READY("SIGN_UP_READY", "파트너 가입 준비"),

    /**
     * 파트너 탈퇴
     */
    DELETED("DELETED", "파트너 탈퇴");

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

    public Boolean is(PartnerStateType type) {
        return this == type;
    }
}