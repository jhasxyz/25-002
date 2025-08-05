package app.orbit.core.domain.partner.db.repository.query;

import app.orbit.core.domain.partner.db.entity.PartnerUser;
import app.orbit.core.domain.partner.db.repository.querydsl.PartnerUserQuerydslRepository;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 파트너 회원 쿼리 인터페이스
 */
public interface PartnerUserQueryRepository extends JpaRepository<PartnerUser, Long>, PartnerUserQuerydslRepository {
    // ...
}