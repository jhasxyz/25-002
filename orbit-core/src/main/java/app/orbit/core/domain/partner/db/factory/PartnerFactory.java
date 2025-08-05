package app.orbit.core.domain.partner.db.factory;

import app.orbit.core.domain.partner.db.PartnerValidator;
import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.partner.db.entity.PartnerUser;
import app.orbit.core.domain.partner.db.factory.payload.PartnerCreateDto;
import app.orbit.core.domain.partner.db.factory.payload.PartnerUserCreateDto;
import app.orbit.core.domain.user.db.entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 파트너 관련 팩토리 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class PartnerFactory {
    private final PartnerValidator partnerValidator;

    /**
     * 파트너로 변환한다.
     */
    public Partner toPartner(User user, PartnerCreateDto partnerDto) {
        return Partner.create(user, partnerDto.profileName(), partnerDto.profileEmail(), partnerDto.profilePhoneNumber(), partnerValidator);
    }

    /**
     * 파트너 회원로 변환한다.
     */
    public PartnerUser toPartnerUser(User user, Partner partner, PartnerUserCreateDto partnerUserDto) {
        return PartnerUser.create(user, partner, partnerUserDto.roleType(), partnerValidator);
    }
}