package app.orbit.core.domain.partner.service.logic;

import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.partner.db.entity.PartnerProfile;
import app.orbit.core.domain.partner.service.PartnerService;
import app.orbit.core.domain.partner.db.repository.PartnerQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 파트너 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PartnerServiceLogic implements PartnerService {
    private final PartnerQuery partnerQuery;

    @Override
    @Transactional
    public Partner createPartner(Partner partner) {
        return partnerQuery.querySavePartner(partner);
    }

    @Override
    @Transactional
    public Partner changePartnerProfile(Partner partner, PartnerProfile profile) {
        // 파트너 프로필을 수정한다.
        partner.updateProfile(profile);

        return partner;
    }
}