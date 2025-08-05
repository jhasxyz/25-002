package app.orbit.core.domain.partner.db.entity;

import app.orbit.core.domain.partner.db.PartnerValidator;
import app.orbit.core.domain.partner.db.entity.type.PartnerRoleType;
import app.orbit.core.domain.partner.db.entity.type.PartnerStateType;
import app.orbit.core.domain.partner.db.entity.type.PartnerUserRoleType;
import app.orbit.core.domain.partner.db.entity.type.PartnerUserStateType;
import app.orbit.core.domain.partner.event.PartnerCreateEvent;
import app.orbit.core.domain.partner.event.PartnerUserCreateEvent;
import app.orbit.core.domain.partner.exception.PartnerException;
import app.orbit.core.domain.partner.exception.type.PartnerExceptionResultType;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.global.db.rds.entity.AbstractEntity;
import app.orbit.core.global.db.rds.meta.DomainEntity;
import app.orbit.core.global.event.EventPublisher;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 파트너 클래스
 */
@Getter
@Entity
@Table(
    name = "partner",
    indexes = {
        // @Index(name = "partner_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "partner_uk_1", columnNames = {"profile_name"}),
        @UniqueConstraint(name = "partner_uk_2", columnNames = {"profile_email"}),
        @UniqueConstraint(name = "partner_uk_3", columnNames = {"profile_phone_number"}),
        // @UniqueConstraint(name = "partner_uk_4", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Partner extends AbstractEntity implements DomainEntity {

    /**
     * 파트너 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 파트너 프로필
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "name", column = @Column(name = "profile_name", nullable = false)),
        @AttributeOverride(name = "email", column = @Column(name = "profile_email", nullable = false)),
        @AttributeOverride(name = "phone.number", column = @Column(name = "profile_phone_number", nullable = false)),
        @AttributeOverride(name = "picture.image", column = @Column(name = "profile_picture_image", nullable = true)),
    })
    private PartnerProfile profile;

    /**
     * 파트너 권한 유형
     */
    @Enumerated(value = EnumType.STRING)
    private PartnerRoleType roleType;

    /**
     * 파트너 상태 유형
     */
    @Enumerated(value = EnumType.STRING)
    private PartnerStateType stateType;

    /**
     * 회원 [파트너 회원(마스터)]
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    /**
     * 파트너 회원 목록
     */
    @OneToMany(mappedBy = "partner", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private final List<PartnerUser> partnerUsers = new ArrayList<>();

    /**
     * 파트너 생성을 후처리한다.
     */
    @PostPersist
    public void postPersist() {
        EventPublisher.set(PartnerCreateEvent.create(this.id, this.getProfile().getName(), this.getProfile().getEmail(), this.user.getId(), this.user.getName(), this.user.getProfile().getName(), this.user.getProfile().getEmail()));
    }

    /**
     * 파트너를 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public Partner(User user, PartnerProfile profile, PartnerRoleType roleType, PartnerStateType stateType) {
        this.user = user;
        this.profile = profile;
        this.roleType = roleType;
        this.stateType = stateType;
    }

    /**
     * 파트너를 생성한다.
     */
    public static Partner create(User user, String profileName, String profileEmail, String profilePhoneNumber, PartnerValidator partnerValidator) {
        Partner partner = Partner.builder()
                .user(user)
                .profile(PartnerProfile.create(profileName, profileEmail, profilePhoneNumber))
                .roleType(PartnerRoleType.PRO)
                .stateType(PartnerStateType.SIGN_UP)
                .build();

        partnerValidator.validateCreatePartner(partner);

        return partner;
    }

    /**
     * 파트너 회원을 추가한다.
     */
    public void addPartnerUsers(List<PartnerUser> partnerUsers, Boolean isPartnerUserMaster) {
        partnerUsers.forEach(this::validateHasPartnerUser);
        this.partnerUsers.addAll(partnerUsers);

        if (isPartnerUserMaster) {
            partnerUsers.forEach(PartnerUser::activate);
        } else {
            partnerUsers.forEach(partnerUser -> EventPublisher.set(PartnerUserCreateEvent.create(
                    this.id,
                    this.getProfile().getName(),
                    partnerUser.getId(),
                    this.user.getId(),
                    this.user.getName(),
                    this.user.getProfile().getName(),
                    this.user.getProfile().getEmail()
            )));
        }
    }

    /**
     * 파트너 프로필을 수정한다.
     */
    public void updateProfile(PartnerProfile partnerProfile) {
        this.profile.update(partnerProfile);
    }

    /**
     * 파트너 회원을 가져온다. [슈퍼 호스트]
     */
    public PartnerUser getPartnerUserMaster() {
        return this.partnerUsers.stream()
                .filter(partnerUser -> partnerUser.getRoleType().isMaster())
                .findFirst()
                .orElseThrow(() -> new PartnerException(PartnerExceptionResultType.PARTNER_USER_NOT_EXISTED));
    }

    /**
     * 파트너 회원을 가져온다.
     */
    public PartnerUser getPartnerUserMember(Long userId) {
        return this.partnerUsers.stream()
                .filter(partnerUser -> partnerUser.getUser().getId().equals(userId))
                .findFirst()
                .orElseThrow(() -> new PartnerException(PartnerExceptionResultType.PARTNER_USER_NOT_EXISTED));
    }

    /**
     * 회원 ID 목록을 가져온다.
     */
    public List<Long> getUserIds() {
        return this.partnerUsers.stream().map(partnerUser -> partnerUser.getUser().getId()).collect(Collectors.toList());
    }

    /**
     * 해당 회원을 확인한다.
     * - 파트너 회원 여부
     * - 파트너 회원 마스터 권한 여부
     */
    public Boolean isPartnerUserMaster(Long userId) {
        // return this.user.getId().equals(userId);
        return this.partnerUsers.stream().anyMatch(partnerUser -> partnerUser.getUser().getId().equals(userId) && partnerUser.getRoleType().isMaster());
    }

    /**
     * 해당 회원을 확인한다.
     * - 파트너 회원 여부
     * - 파트너 회원 멤버 권한 여부
     */
    public Boolean isPartnerUserMember(Long userId) {
        return this.partnerUsers.stream().anyMatch(partnerUser -> partnerUser.getUser().getId().equals(userId) && partnerUser.getRoleType().isMember());
    }

    /**
     * 해당 회원을 확인한다.
     * - 파트너 회원 여부
     */
    public Boolean isPartnerUser(Long userId, PartnerUserStateType partnerUserStateType) {
        return this.partnerUsers.stream().anyMatch(partnerUser -> partnerUser.getUser().getId().equals(userId) && partnerUser.getStateType().is(partnerUserStateType));
    }

    /**
     * 파트너 회원을 수정한다.
     * - 파트너 회원 권한
     */
    public void updatePartnerUserRoleType(Long userId, PartnerUserRoleType partnerUserRoleType) {
        // 파트너 회원(마스터) 권한은 수정할 수 없다.
        if (this.user.getId().equals(userId)) {
            throw new PartnerException(PartnerExceptionResultType.PARTNER_USER_ROLE_MASTER_NOT_CHANGEABLE);
        }

        this.partnerUsers.stream()
                .filter(partnerUser -> partnerUser.getUser().getId().equals(userId))
                .findFirst()
                .orElseThrow(() -> new PartnerException(PartnerExceptionResultType.PARTNER_USER_NOT_EXISTED))
                .updateRole(partnerUserRoleType);
    }

    /**
     * 파트너 회원을 삭제한다.
     */
    public void removePartnerUser(Long userId) {
        if (this.isPartnerUser(userId, PartnerUserStateType.SIGN_UP)) {
            throw new PartnerException(PartnerExceptionResultType.PARTNER_USER_ALREADY_EXISTED);
        }

        this.partnerUsers.remove(this.getPartnerUserMember(userId));
    }

    /**
     * 파트너 회원을 검증한다.
     * - 파트너 회원 소속 여부
     */
    public void validateHasPartnerUser(PartnerUser partnerUser) {
        this.validateHasPartnerUser(partnerUser.getUser().getId());
    }

    /**
     * 회원을 검증한다.
     * - 파트너 회원 소속 여부
     */
    public void validateHasPartnerUser(Long userId) {
        if (this.hasPartnerUser(userId)) {
            throw new PartnerException(PartnerExceptionResultType.PARTNER_USER_ALREADY_EXISTED);
        }
    }

    /**
     * 회원을 검증한다.
     * - 파트너 회원 멤버 권한 여부
     */
    public void validateIsPartnerUserMember(Long userId) {
        this.validateIsPartnerUser(userId);

        if (!this.user.getId().equals(userId) && !this.isPartnerUserMember(userId)) {
            throw new PartnerException(PartnerExceptionResultType.USER_NOT_PARTNER_USER_ROLE_MEMBER);
        }
    }

    /**
     * 회원을 검증한다.
     * - 파트너 회원 마스터 권한 여부
     */
    public void validateIsPartnerUserMaster(Long userId) {
        this.validateIsPartnerUser(userId);

        if (!this.user.getId().equals(userId)) {
            throw new PartnerException(PartnerExceptionResultType.USER_NOT_PARTNER_USER_ROLE_MASTER);
        }
    }

    /**
     * 회원을 검증한다.
     * - 파트너 회원 여부
     */
    public void validateIsPartnerUser(Long userId) {
        if (!this.hasPartnerUser(userId)) {
            throw new PartnerException(PartnerExceptionResultType.USER_NOT_PARTNER_USER_ROLE);
        }
    }

    /**
     * 회원을 검증한다.
     * - 파트너 회원 여부
     * - 파트너 회원 상태(가입) 여부
     */
    public void validateIsPartnerUserMembership(Long userId) {
        if (!this.isPartnerUser(userId, PartnerUserStateType.SIGN_UP)) {
            throw new PartnerException(PartnerExceptionResultType.USER_NOT_PARTNER_USER_MEMBERSHIP);
        }
    }

    /**
     * 파트너 회원을 확인한다.
     * - 파트너 회원 여부
     */
    public Boolean hasPartnerUser(PartnerUser partnerUser) {
        return this.hasPartnerUser(partnerUser.getUser().getId());
    }

    /**
     * 회원을 확인한다.
     * - 파트너 회원 여부
     */
    public Boolean hasPartnerUser(Long userId) {
        return this.partnerUsers.stream().anyMatch(partnerUser -> partnerUser.getUser().getId().equals(userId));
    }
}