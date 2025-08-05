package app.orbit.core.domain.user.db.factory;

import app.orbit.core.domain.user.db.UserValidator;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.factory.payload.UserCreateDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * 회원 관련 팩토리 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class UserFactory {
    private final UserValidator userValidator;
    private final PasswordEncoder passwordEncoder;

    /**
     * 회원으로 변환한다.
     */
    public User toUser(UserCreateDto userDto) {
        return User.create(userDto.name(), passwordEncoder.encode(userDto.password()), userDto.profileName(), userDto.profileEmail(), userDto.profilePhoneNumber(), userValidator);
    }
}