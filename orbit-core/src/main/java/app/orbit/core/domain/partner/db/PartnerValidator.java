package app.orbit.core.domain.partner.db;

import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.partner.db.entity.PartnerUser;
import app.orbit.core.domain.partner.exception.PartnerException;
import app.orbit.core.domain.partner.exception.type.PartnerExceptionResultType;
import app.orbit.core.domain.partner.db.repository.PartnerQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 파트너 유효성 검증 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class PartnerValidator {
    private final PartnerQuery partnerQuery;

    /**
     * 파트너 생성을 검증한다.
     */
    public void validateCreatePartner(Partner partner) {
        // 파트너 조건을 검증한다. [파트너 프로필 이름]
        this.validatePartnerProfileNameNotUsed(partner);
        // 파트너 조건을 검증한다. [파트너 프로필 이메일]
        this.validatePartnerProfileEmailNotUsed(partner);
        // 파트너 조건을 검증한다. [파트너 프로필 전화 번호]
        this.validatePartnerProfilePhoneNumberNotUsed(partner);
    }

    /**
     * 파트너 회원 생성을 검증한다.
     */
    public void validateCreatePartnerUser(PartnerUser partnerUser) {
        // ...
    }

    /**
     * 파트너 조건을 검증한다.
     * - 이미 사용 중인 프로필 이름은 사용할 수 없다.
     */
    public void validatePartnerProfileNameNotUsed(Partner partner) {
        if (partnerQuery.queryGetPartnerExistenceByPartnerProfileName(partner.getProfile().getName())) {
            throw new PartnerException(PartnerExceptionResultType.PARTNER_ALREADY_EXISTED);
        }
    }

    /**
     * 파트너 조건을 검증한다.
     * - 이미 사용 중인 프로필 이메일은 사용할 수 없다.
     */
    public void validatePartnerProfileEmailNotUsed(Partner partner) {
        if (partnerQuery.queryGetPartnerExistenceByPartnerProfileEmail(partner.getProfile().getEmail())) {
            throw new PartnerException(PartnerExceptionResultType.PARTNER_ALREADY_EXISTED);
        }
    }

    /**
     * 파트너 조건을 검증한다.
     * - 이미 사용 중인 프로필 전화 번호는 사용할 수 없다.
     */
    public void validatePartnerProfilePhoneNumberNotUsed(Partner partner) {
        if (partnerQuery.queryGetPartnerExistenceByPartnerProfilePhoneNumber(partner.getProfile().getPhone().getNumber())) {
            throw new PartnerException(PartnerExceptionResultType.PARTNER_ALREADY_EXISTED);
        }
    }
}