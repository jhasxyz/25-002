package app.orbit.core.domain.user.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 회원 권한 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum UserRoleType {

    /**
     * 멤버
     */
    MEMBER("USER", "멤버"),

    /**
     * 마스터
     */
    MASTER("MASTER", "마스터");

    private final String code;
    private final String content;

    public Boolean isMember() {
        return this == MEMBER;
    }

    public Boolean isMaster() {
        return this == MASTER;
    }

    public Boolean is(UserRoleType type) {
        return this == type;
    }
}