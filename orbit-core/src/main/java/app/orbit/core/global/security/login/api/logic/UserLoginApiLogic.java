package app.orbit.core.global.security.login.api.logic;

import app.orbit.core.global.security.SecurityUtils;
import app.orbit.core.global.security.login.api.UserLoginApi;
import app.orbit.core.global.security.login.payload.request.UserLoginRequestDto;
import app.orbit.core.global.security.login.payload.response.UserLoginResponseDto;
import app.orbit.core.global.security.login.service.UserLoginService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 회원 로그인 API 로직
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = {"/api"})
public class UserLoginApiLogic implements UserLoginApi {
    private final UserLoginService userLoginService;

    @Override
    @PostMapping(value = {"/users/login"})
    public ResponseEntity<?> login(
        @RequestBody(required = true) UserLoginRequestDto userDto
    ) {
        UserLoginResponseDto apiResult = userLoginService.loginBy(userDto);

        if (apiResult.isSuccess()) {
            return ResponseEntity.status(HttpStatus.OK)
                    .header(HttpHeaders.AUTHORIZATION, apiResult.access().token())
                    .header(HttpHeaders.SET_COOKIE, SecurityUtils.createAccessResetTokenCookie(apiResult.accessReset().token(), apiResult.accessReset().tokenExpiry()).toString())
                    .build();
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .build();
        }
    }
}