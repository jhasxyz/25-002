package app.orbit.core.domain.partner.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 파트너 권한 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum PartnerRoleType {

    /**
     * 프로
     */
    PRO("PRO", "프로"),

    /**
     * 프리미엄
     */
    PREMIUM("PREMIUM", "프리미엄"),

    /**
     * 프리미엄+
     */
    PREMIUM_PLUS("PREMIUM_PLUS", "프리미엄+");

    private final String code;
    private final String content;

    public Boolean isPro() {
        return this == PRO;
    }

    public Boolean isPremium() {
        return this == PREMIUM;
    }

    public Boolean isPremiumPlus() {
        return this == PREMIUM_PLUS;
    }

    public Boolean is(PartnerRoleType type) {
        return this == type;
    }
}