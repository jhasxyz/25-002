package app.orbit.core.domain.partner.db.entity;

import app.orbit.core.domain.partner.db.PartnerValidator;
import app.orbit.core.domain.partner.db.entity.type.PartnerUserRoleType;
import app.orbit.core.domain.partner.db.entity.type.PartnerUserStateType;
import app.orbit.core.domain.partner.exception.PartnerException;
import app.orbit.core.domain.partner.exception.type.PartnerExceptionResultType;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.global.db.rds.entity.AbstractEntity;
import app.orbit.core.global.db.rds.meta.DomainEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 파트너 회원 클래스
 */
@Getter
@Entity
@Table(
    name = "partner_user",
    indexes = {
        // @Index(name = "partner_user_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "partner_user_uk_1", columnNames = {"user_id", "partner_id"}),
        // @UniqueConstraint(name = "partner_user_uk_2", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PartnerUser extends AbstractEntity implements DomainEntity {

    /**
     * 파트너 회원 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 파트너 회원 권한 유형
     */
    @Enumerated(value = EnumType.STRING)
    private PartnerUserRoleType roleType;

    /**
     * 파트너 회원 상태 유형
     */
    @Enumerated(value = EnumType.STRING)
    private PartnerUserStateType stateType;

    /**
     * 회원
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    /**
     * 파트너
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private Partner partner;

    /**
     * 파트너 회원을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public PartnerUser(User user, Partner partner, PartnerUserRoleType roleType, PartnerUserStateType stateType) {
        this.user = user;
        this.partner = partner;
        this.roleType = roleType;
        this.stateType = stateType;
    }

    /**
     * 파트너 회원을 생성한다.
     * - 파트너 회원 권한 (게스트 권한)
     * - 파트너 회원 상태 (비활성화 상태)
     */
    public static PartnerUser create(User user, Partner partner, PartnerUserRoleType roleType, PartnerValidator partnerValidator) {
        PartnerUser partnerUser = PartnerUser.builder()
                .user(user)
                .partner(partner)
                .roleType(roleType)
                .stateType(PartnerUserStateType.SIGN_UP_READY)
                .build();

        partnerValidator.validateCreatePartnerUser(partnerUser);

        return partnerUser;
    }

    /**
     * 파트너 회원을 활성화한다.
     */
    public void activate() {
        if (this.stateType.isSignUp()) {
            throw new PartnerException(PartnerExceptionResultType.PARTNER_USER_ALREADY_EXISTED);
        }

        this.updateStateType(PartnerUserStateType.SIGN_UP);
    }

    /**
     * 파트너 회원을 수정한다.
     * - 파트너 회원 권한
     */
    public void updateRole(PartnerUserRoleType roleType) {
        this.roleType = roleType;
    }

    /**
     * 파트너 회원을 수정한다.
     * - 파트너 회원 상태
     */
    public void updateStateType(PartnerUserStateType stateType) {
        this.stateType = stateType;
    }
}