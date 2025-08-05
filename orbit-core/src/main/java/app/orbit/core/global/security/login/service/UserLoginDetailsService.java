package app.orbit.core.global.security.login.service;

import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.repository.UserQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserLoginDetailsService implements UserDetailsService {
    private final UserQuery userQuery;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String userName) {
        // ... authenticationManager.authenticate() ...
        return this.getUserBy(userName);
    }

    @Transactional(readOnly = true)
    public UserDetails getUserBy(Long userId) {
        User user = userQuery.queryGetUserByUserId(userId);

        return UserLoginDetails.create(user);
    }

    @Transactional(readOnly = true)
    public UserDetails getUserBy(String userName) {
        User user = userQuery.queryGetUserByUserName(userName);

        return UserLoginDetails.create(user);
    }
}