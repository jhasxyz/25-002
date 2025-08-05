package app.orbit.core.domain.partner.db.repository;

import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.partner.db.entity.type.PartnerUserStateType;
import app.orbit.core.domain.partner.db.repository.query.PartnerQueryRepository;
import app.orbit.core.domain.partner.exception.PartnerException;
import app.orbit.core.domain.partner.exception.type.PartnerExceptionResultType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * 파트너 쿼리 핸들러 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PartnerQuery {
    private final PartnerQueryRepository partnerRepository;

    /**
     * 파트너를 저장한다.
     */
    @Transactional
    public Partner querySavePartner(Partner partner) {
        return partnerRepository.save(partner);
    }

    /**
     * 파트너를 조회한다.
     */
    @Transactional(readOnly = true)
    public Partner queryGetPartnerByPartnerId(Long partnerId) {
        return partnerRepository.getPartnerByPartnerId(partnerId).orElseThrow(() -> new PartnerException(PartnerExceptionResultType.PARTNER_NOT_EXISTED));
    }

    /**
     * 파트너를 조회한다.
     */
    @Transactional(readOnly = true)
    public Partner queryGetPartnerByProductGroupId(Long productGroupId) {
        return partnerRepository.getPartnerByProductGroupId(productGroupId).orElseThrow(() -> new PartnerException(PartnerExceptionResultType.PARTNER_NOT_EXISTED));
    }

    /**
     * 파트너를 조회한다.
     */
    @Transactional(readOnly = true)
    public Boolean queryGetPartnerExistenceByPartnerProfileName(String partnerProfileName) {
        return partnerRepository.getPartnerExistenceByPartnerProfileName(partnerProfileName);
    }

    /**
     * 파트너를 조회한다.
     */
    @Transactional(readOnly = true)
    public Boolean queryGetPartnerExistenceByPartnerProfileEmail(String partnerProfileEmail) {
        return partnerRepository.getPartnerExistenceByPartnerProfileEmail(partnerProfileEmail);
    }

    /**
     * 파트너를 조회한다.
     */
    @Transactional(readOnly = true)
    public Boolean queryGetPartnerExistenceByPartnerProfilePhoneNumber(String partnerProfilePhoneNumber) {
        return partnerRepository.getPartnerExistenceByPartnerProfilePhoneNumber(partnerProfilePhoneNumber);
    }

    /**
     * 파트너 목록을 조회한다.
     * - 해당 회원이 속한 파트너 목록
     * - 초대 수락한 파트너 목록
     */
    @Transactional(readOnly = true)
    public List<Partner> queryGetPartnersByUserId(Long userId) {
        return partnerRepository.getPartnersByUserId(userId, PartnerUserStateType.SIGN_UP);
    }

    /**
     * 파트너 목록을 조회한다.
     * - 해당 회원이 속한 파트너 목록
     */
    @Transactional(readOnly = true)
    public Slice<Partner> queryGetPartnerPageSliceByUserId(Long userId, Pageable pageable) {
        return partnerRepository.getPartnersPageSliceByUserId(userId, PartnerUserStateType.SIGN_UP, pageable);
    }
}