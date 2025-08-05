package app.orbit.core.domain.partner.service;

import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.partner.db.entity.PartnerProfile;

/**
 * 파트너 서비스 인터페이스
 */
public interface PartnerService {

    /**
     * 파트너를 생성한다.
     */
    Partner createPartner(
        Partner partner
    );

    /**
     * 파트너 프로필을 수정한다.
     */
    Partner changePartnerProfile(
        Partner partner,
        PartnerProfile profile
    );
}