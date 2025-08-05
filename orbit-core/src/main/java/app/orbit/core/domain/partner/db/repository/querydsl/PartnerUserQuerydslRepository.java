package app.orbit.core.domain.partner.db.repository.querydsl;

import app.orbit.core.domain.partner.db.entity.PartnerUser;
import java.util.Optional;

/**
 * 파트너 회원 쿼리 인터페이스
 */
public interface PartnerUserQuerydslRepository {

    /**
     * 파트너 회원을 조회한다.
     */
    Optional<PartnerUser> getPartnerUserByUserIdAndPartnerId(
        Long userId,
        Long partnerId
    );
}