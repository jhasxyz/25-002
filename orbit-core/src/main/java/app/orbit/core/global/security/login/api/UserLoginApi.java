package app.orbit.core.global.security.login.api;

import app.orbit.core.global.security.login.payload.request.UserLoginRequestDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

/**
 * 회원 로그인 API
 */
@Tag(name = "User Login", description = "회원 로그인 APIs")
public interface UserLoginApi {

    @Operation(summary = "회원 로그인", description = "로그인을 요청한다.")
    ResponseEntity<?> login(
        UserLoginRequestDto userDto
    );
}