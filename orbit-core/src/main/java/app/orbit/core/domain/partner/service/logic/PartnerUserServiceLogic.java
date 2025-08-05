package app.orbit.core.domain.partner.service.logic;

import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.partner.db.entity.PartnerUser;
import app.orbit.core.domain.partner.db.entity.type.PartnerUserRoleType;
import app.orbit.core.domain.partner.db.entity.type.PartnerUserStateType;
import app.orbit.core.domain.partner.service.PartnerUserService;
import app.orbit.core.domain.user.db.entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * 파트너 회원 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PartnerUserServiceLogic implements PartnerUserService {

    @Override
    @Transactional
    public Partner createPartnerUser(Partner partner, PartnerUser partnerUser) {
        // 파트너 회원을 추가한다.
        partner.addPartnerUsers(List.of(partnerUser), partnerUser.getRoleType().isMaster());

        return partner;
    }

    @Override
    @Transactional
    public Partner changePartnerUserRole(Long userId, Partner partner, PartnerUserRoleType partnerUserRoleType) {
        partner.updatePartnerUserRoleType(userId, partnerUserRoleType);

        return partner;
    }

    @Override
    @Transactional
    public Partner changePartnerUserState(PartnerUser partnerUser, PartnerUserStateType partnerUserStateType) {
        // 회원을 조회한다.
        User user = partnerUser.getUser();
        // 파트너를 조회한다.
        Partner partner = partnerUser.getPartner();
        // 파트너 회원을 활성화한다.
        partner.getPartnerUserMember(user.getId()).activate();

        return partner;
    }

    @Override
    @Transactional
    public Partner deletePartnerUser(PartnerUser partnerUser) {
        // 회원을 조회한다.
        User user = partnerUser.getUser();
        // 파트너를 조회한다.
        Partner partner = partnerUser.getPartner();
        // 파트너 회원을 삭제한다.
        partner.removePartnerUser(user.getId());

        return partner;
    }
}