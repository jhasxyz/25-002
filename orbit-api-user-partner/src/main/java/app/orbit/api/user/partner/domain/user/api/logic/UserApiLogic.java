package app.orbit.api.user.partner.domain.user.api.logic;

import app.orbit.api.user.partner.domain.user.api.UserApi;
import app.orbit.api.user.partner.domain.user.payload.request.UserCreateRequestDto;
import app.orbit.api.user.partner.domain.user.payload.response.UserGetResponseDto;
import app.orbit.api.user.partner.domain.user.service.UserApiService;
import app.orbit.core.global.api.ServerResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = {"/api"})
public class UserApiLogic implements UserApi {
    private final UserApiService userApiService;

    @Override
    @PostMapping(value = {"/users"})
    public ResponseEntity<ServerResult<UserGetResponseDto>> createUser(
        UserCreateRequestDto userDto
    ) {
        ServerResult<UserGetResponseDto> result = ServerResult.ok(userApiService.createUser(userDto));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/users"})
    public ResponseEntity<ServerResult<UserGetResponseDto>> getUser(
        // ...
    ) {
        ServerResult<UserGetResponseDto> result = ServerResult.ok(userApiService.getUser());

        return new ResponseEntity<>(result, result.status());
    }
}