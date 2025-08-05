package app.orbit.core.domain.user.db.entity;

import app.orbit.core.domain.user.db.UserValidator;
import app.orbit.core.domain.user.db.entity.type.UserRoleType;
import app.orbit.core.domain.user.db.entity.type.UserStateType;
import app.orbit.core.domain.user.event.UserCreateEvent;
import app.orbit.core.domain.user.exception.UserException;
import app.orbit.core.domain.user.exception.type.UserExceptionResultType;
import app.orbit.core.global.db.rds.entity.AbstractEntity;
import app.orbit.core.global.db.rds.meta.DomainEntity;
import app.orbit.core.global.event.EventPublisher;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 회원 클래스
 */
@Getter
@Entity
@Table(
    name = "user",
    indexes = {
        // @Index(name = "user_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "user_uk_1", columnNames = {"name"}),
        @UniqueConstraint(name = "user_uk_2", columnNames = {"profile_email"}),
        @UniqueConstraint(name = "user_uk_3", columnNames = {"profile_phone_number"}),
        // @UniqueConstraint(name = "user_uk_4", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends AbstractEntity implements DomainEntity {

    /**
     * 회원 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 회원 이름 [로그인 아이디]
     */
    @Column(nullable = false)
    private String name;

    /**
     * 회원 비밀번호 [로그인 비밀번호]
     */
    @Column(nullable = false)
    private String password;

    /**
     * 회원 프로필
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "name", column = @Column(name = "profile_name", nullable = false)),
        @AttributeOverride(name = "email", column = @Column(name = "profile_email", nullable = false)),
        @AttributeOverride(name = "phone.number", column = @Column(name = "profile_phone_number", nullable = false)),
        @AttributeOverride(name = "picture.image", column = @Column(name = "profile_picture_image", nullable = true)),
    })
    private UserProfile profile;

    /**
     * 회원 권한 유형
     */
    @Enumerated(value = EnumType.STRING)
    private UserRoleType roleType;

    /**
     * 회원 상태 유형
     */
    @Enumerated(value = EnumType.STRING)
    private UserStateType stateType;

    /**
     * 회원 생성을 후처리한다.
     */
    @PostPersist
    public void postPersist() {
        EventPublisher.set(UserCreateEvent.create(this.id, this.name, this.getProfile().getName(), this.getProfile().getEmail()));
    }

    /**
     * 회원을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public User(String name, String password, UserProfile profile, UserRoleType roleType, UserStateType stateType) {
        this.name = name;
        this.password = password;
        this.profile = profile;
        this.roleType = roleType;
        this.stateType = stateType;
    }

    /**
     * 회원을 생성한다.
     */
    public static User create(String name, String password, String profileName, String profileEmail, String profilePhoneNumber, UserValidator userValidator) {
        // 회원 프로필을 생성한다.
        UserProfile userProfile = UserProfile.create(profileName, profileEmail, profilePhoneNumber);
        // 회원을 생성한다.
        User user = User.builder()
                .name(name)
                .password(password)
                .profile(userProfile)
                .roleType(UserRoleType.MEMBER)
                .stateType(UserStateType.SIGN_UP)
                .build();
        // 회원 생성을 검증한다.
        userValidator.validateUserCreate(user);

        return user;
    }

    /**
     * 회원 권한을 검증한다.
     */
    public void validateUserMaster() {
        if (!this.isUserMaster()) {
            throw new UserException(UserExceptionResultType.USER_ROLE_NOT_MASTER);
        }
    }

    /**
     * 회원 권한을 확인한다.
     */
    public Boolean isUserMaster() {
        return this.roleType.isMaster();
    }

    /**
     * 회원 상태 유형을 수정한다.
     */
    public void updateStateType(UserStateType stateType) {
        this.stateType = stateType;
    }

    /**
     * 회원을 삭제한다.
     */
    public void delete() {
        if (this.stateType.isDeleted()) {
            throw new UserException(UserExceptionResultType.USER_ALREADY_DELETED);
        }

        this.updateStateType(UserStateType.DELETED);
    }
}