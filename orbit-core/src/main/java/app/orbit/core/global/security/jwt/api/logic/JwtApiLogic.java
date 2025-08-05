package app.orbit.core.global.security.jwt.api.logic;

import app.orbit.core.global.security.SecurityUtils;
import app.orbit.core.global.security.jwt.api.JwtApi;
import app.orbit.core.global.security.jwt.payload.response.JwtReissueResponseDto;
import app.orbit.core.global.security.jwt.service.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = {"/api"})
public class JwtApiLogic implements JwtApi {
    private final JwtService jwtService;

    @Override
    @PostMapping(value = {"/tokens/reissue"})
    public ResponseEntity<?> reissue(
        @CookieValue(required = true, value = "Access-Reset-Token") String token
    ) {
        JwtReissueResponseDto apiResult = jwtService.reissueBy(token);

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