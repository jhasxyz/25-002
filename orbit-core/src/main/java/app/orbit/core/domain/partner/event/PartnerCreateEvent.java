package app.orbit.core.domain.partner.event;

import app.orbit.core.global.event.Event;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

/**
 * 파트너 가입 이벤트 클래스
 */
@Getter
public class PartnerCreateEvent extends Event {

    /**
     * 파트너 ID
     */
    private final Long partnerId;

    /**
     * 파트너 프로필 이름
     */
    private final String partnerProfileName;

    /**
     * 파트너 프로필 이메일
     */
    private final String partnerProfileEmail;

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
     * 파트너 가입 이벤트를 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public PartnerCreateEvent(Long partnerId, String partnerProfileName, String partnerProfileEmail, Long userId, String userName, String userProfileName, String userProfileEmail) {
        this.partnerId = partnerId;
        this.partnerProfileName = partnerProfileName;
        this.partnerProfileEmail = partnerProfileEmail;
        this.userId = userId;
        this.userName = userName;
        this.userProfileName = userProfileName;
        this.userProfileEmail = userProfileEmail;
    }

    /**
     * 파트너 가입 이벤트를 생성한다.
     */
    public static PartnerCreateEvent create(Long partnerId, String partnerProfileName, String partnerProfileEmail, Long userId, String userName, String userProfileName, String userProfileEmail) {
        return PartnerCreateEvent.builder()
                .partnerId(partnerId)
                .partnerProfileName(partnerProfileName)
                .partnerProfileEmail(partnerProfileEmail)
                .userId(userId)
                .userName(userName)
                .userProfileName(userProfileName)
                .userProfileEmail(userProfileEmail)
                .build();
    }
}