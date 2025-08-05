package app.orbit.core.global.security.logout.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

/**
 * 회원 로그아웃 API
 */
@Tag(name = "User Logout", description = "회원 로그아웃 APIs")
public interface UserLogoutApi {

    @Operation(summary = "회원 로그아웃", description = "로그아웃을 요청한다.")
    ResponseEntity<?> logout(
        String token
    );
}