package app.orbit.core.global.security.logout.api.logic;

import app.orbit.core.global.security.SecurityUtils;
import app.orbit.core.global.security.logout.api.UserLogoutApi;
import app.orbit.core.global.security.logout.payload.response.UserLogoutResponseDto;
import app.orbit.core.global.security.logout.service.UserLogoutService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Date;

/**
 * 회원 로그아웃 API 로직
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = {"/api"})
public class UserLogoutApiLogic implements UserLogoutApi {
    private final UserLogoutService userLogoutService;

    @Override
    @PostMapping(value = {"/users/logout"})
    public ResponseEntity<?> logout(
        @RequestHeader(required = true, value = HttpHeaders.AUTHORIZATION) String token
    ) {
        UserLogoutResponseDto apiResult = userLogoutService.logoutBy(token);

        if (apiResult.isSuccess()) {
            return ResponseEntity.status(HttpStatus.OK)
                    .header(HttpHeaders.SET_COOKIE, SecurityUtils.createAccessResetTokenCookie("", new Date()).toString())
                    .build();
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .build();
        }
    }
}