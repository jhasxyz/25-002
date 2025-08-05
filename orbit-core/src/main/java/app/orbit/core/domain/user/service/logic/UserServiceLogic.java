package app.orbit.core.domain.user.service.logic;

import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.repository.UserQuery;
import app.orbit.core.domain.user.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 회원 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceLogic implements UserService {
    private final UserQuery userQuery;

    @Override
    @Transactional
    public User createUser(User user) {
        return userQuery.querySave(user);
    }

    @Override
    @Transactional
    public User deleteUser(Long userId) {
        // 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(userId);
        // 회원을 삭제한다.
        user.delete();

        return user;
    }
}