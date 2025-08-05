package app.orbit.core.domain.partner.db.repository.query;

import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.partner.db.repository.querydsl.PartnerQuerydslRepository;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 파트너 쿼리 인터페이스
 */
public interface PartnerQueryRepository extends JpaRepository<Partner, Long>, PartnerQuerydslRepository {
    // ...
}