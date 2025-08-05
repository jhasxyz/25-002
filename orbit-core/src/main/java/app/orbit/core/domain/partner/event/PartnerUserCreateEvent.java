package app.orbit.core.domain.partner.event;

import app.orbit.core.global.event.Event;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

/**
 * 파트너 회원 가입 이벤트 클래스
 */
@Getter
public class PartnerUserCreateEvent extends Event {

    /**
     * 파트너 회원 ID
     */
    private final Long partnerUserId;

    /**
     * 파트너 프로필 이름
     */
    private final String partnerProfileName;
    
    /**
     * 파트너 ID
     */
    private final Long partnerId;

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
     * 파트너 회원 가입 이벤트를 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public PartnerUserCreateEvent(Long partnerUserId, String partnerProfileName, Long partnerId, Long userId, String userName, String userProfileName, String userProfileEmail) {
        this.userId = userId;
        this.userName = userName;
        this.userProfileName = userProfileName;
        this.userProfileEmail = userProfileEmail;
        this.partnerId = partnerId;
        this.partnerProfileName = partnerProfileName;
        this.partnerUserId = partnerUserId;
    }

    /**
     * 파트너 회원 가입 이벤트를 생성한다.
     */
    public static PartnerUserCreateEvent create(Long partnerUserId, String partnerProfileName, Long partnerId, Long userId, String userName, String userProfileName, String userProfileEmail) {
        return PartnerUserCreateEvent.builder()
                .userId(userId)
                .userName(userName)
                .userProfileName(userProfileName)
                .userProfileEmail(userProfileEmail)
                .partnerId(partnerId)
                .partnerProfileName(partnerProfileName)
                .partnerUserId(partnerUserId)
                .build();
    }
}