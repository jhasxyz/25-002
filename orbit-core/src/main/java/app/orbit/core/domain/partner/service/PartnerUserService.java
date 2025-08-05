package app.orbit.core.domain.partner.service;

import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.partner.db.entity.PartnerUser;
import app.orbit.core.domain.partner.db.entity.type.PartnerUserRoleType;
import app.orbit.core.domain.partner.db.entity.type.PartnerUserStateType;

/**
 * 파트너 회원 서비스 인터페이스
 */
public interface PartnerUserService {

    /**
     * 파트너 회원을 생성한다. [+ RedissonLock]
     */
    Partner createPartnerUser(
        Partner partner,
        PartnerUser partnerUser
    );

    /**
     * 파트너 회원을 수정한다.
     * - 파트너 회원 권한을 수정한다.
     */
    Partner changePartnerUserRole(
        Long userId,
        Partner partner,
        PartnerUserRoleType partnerUserRoleType
    );

    /**
     * 파트너 회원을 수정한다.
     * - 파트너 회원 상태를 수정한다.
     */
    Partner changePartnerUserState(
        PartnerUser partnerUser,
        PartnerUserStateType partnerUserStateType
    );

    /**
     * 파트너 회원을 삭제한다.
     */
    Partner deletePartnerUser(
        PartnerUser partnerUser
    );
}