package app.orbit.core.domain.partner.db.repository.querydsl;

import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.partner.db.entity.type.PartnerUserStateType;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import java.util.List;
import java.util.Optional;

/**
 * 파트너 쿼리 인터페이스
 */
public interface PartnerQuerydslRepository {

    /**
     * 파트너를 확인한다.
     */
    Boolean getPartnerExistenceByPartnerProfileName(
        String partnerProfileName
    );

    /**
     * 파트너를 확인한다.
     */
    Boolean getPartnerExistenceByPartnerProfileEmail(
        String partnerProfileEmail
    );

    /**
     * 파트너를 확인한다.
     */
    Boolean getPartnerExistenceByPartnerProfilePhoneNumber(
        String partnerProfilePhoneNumber
    );

    /**
     * 파트너를 조회한다.
     */
    Optional<Partner> getPartnerByPartnerId(
        Long partnerId
    );

    /**
     * 파트너를 조회한다.
     */
    Optional<Partner> getPartnerByProductGroupId(
        Long productGroupId
    );

    /**
     * 파트너 목록을 조회한다.
     */
    List<Partner> getPartnersByUserId(
        Long userId,
        PartnerUserStateType partnerUserStateType
    );

    /**
     * 파트너 목록을 조회한다.
     */
    Slice<Partner> getPartnersPageSliceByUserId(
        Long userId,
        PartnerUserStateType partnerUserStateType,
        Pageable pageable
    );
}