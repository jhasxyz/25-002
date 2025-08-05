package app.orbit.api.user.partner.domain.user.service.logic;

import app.orbit.api.user.partner.domain.user.payload.request.UserCreateRequestDto;
import app.orbit.api.user.partner.domain.user.payload.response.UserGetResponseDto;
import app.orbit.api.user.partner.domain.user.service.UserApiService;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.factory.UserFactory;
import app.orbit.core.domain.user.service.UserService;
import app.orbit.core.domain.user.db.repository.UserQuery;
import app.orbit.core.global.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserApiServiceLogic implements UserApiService {
    private final UserQuery userQuery;
    private final UserFactory userFactory;
    private final UserService userService;

    @Override
    @Transactional
    public UserGetResponseDto createUser(UserCreateRequestDto userDto) {
        // 회원을 생성한다.
        User user = userService.createUser(userFactory.toUser(userDto.toUserCreateDto()));

        return UserGetResponseDto.create(user);
    }

    @Override
    @Transactional(readOnly = true)
    public UserGetResponseDto getUser() {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());

        return UserGetResponseDto.create(user);
    }
}