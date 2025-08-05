package app.orbit.core.domain.user.event;

import app.orbit.core.global.event.Event;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

/**
 * 회원 가입 이벤트 클래스
 */
@Getter
public class UserCreateEvent extends Event {

    /**
     * 회원 ID
     */
    private final Long userId;

    /**
     * 회원 이름
     */
    private final String userName;

    /**
     * 회원 프로필 이름
     */
    private final String userProfileName;

    /**
     * 회원 프로필 이메일
     */
    private final String userProfileEmail;

    /**
     * 회원 가입 이벤트를 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public UserCreateEvent(Long userId, String userName, String userProfileName, String userProfileEmail) {
        this.userId = userId;
        this.userName = userName;
        this.userProfileName = userProfileName;
        this.userProfileEmail = userProfileEmail;
    }

    /**
     * 회원 가입 이벤트를 생성한다.
     */
    public static UserCreateEvent create(Long userId, String userName, String userProfileName, String userProfileEmail) {
        return UserCreateEvent.builder()
                .userId(userId)
                .userName(userName)
                .userProfileName(userProfileName)
                .userProfileEmail(userProfileEmail)
                .build();
    }
}