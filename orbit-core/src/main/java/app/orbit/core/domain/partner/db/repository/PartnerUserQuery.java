package app.orbit.core.domain.partner.db.repository;

import app.orbit.core.domain.partner.db.entity.PartnerUser;
import app.orbit.core.domain.partner.db.repository.query.PartnerUserQueryRepository;
import app.orbit.core.domain.partner.exception.PartnerException;
import app.orbit.core.domain.partner.exception.type.PartnerExceptionResultType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 파트너 회원 쿼리 핸들러 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PartnerUserQuery {
    private final PartnerUserQueryRepository partnerUserQueryRepository;

    /**
     * 파트너 회원을 조회한다.
     */
    @Transactional(readOnly = true)
    public PartnerUser queryGetPartnerUserByUserIdAndPartnerId(Long userId, Long partnerId) {
        return partnerUserQueryRepository.getPartnerUserByUserIdAndPartnerId(userId, partnerId).orElseThrow(() -> new PartnerException(PartnerExceptionResultType.PARTNER_USER_NOT_EXISTED));
    }
}