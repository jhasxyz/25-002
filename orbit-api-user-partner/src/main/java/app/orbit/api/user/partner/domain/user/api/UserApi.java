package app.orbit.api.user.partner.domain.user.api;

import app.orbit.api.user.partner.domain.user.payload.request.UserCreateRequestDto;
import app.orbit.api.user.partner.domain.user.payload.response.UserGetResponseDto;
import app.orbit.core.global.api.ServerResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "User", description = "회원 APIs")
@SecurityRequirement(name = "access-token")
public interface UserApi {

    /**
     * 회원을 생성한다.
     */
    @Operation(summary = "회원 생성", description = "")
    ResponseEntity<ServerResult<UserGetResponseDto>> createUser(
        UserCreateRequestDto userDto
    );

    /**
     * 회원을 조회한다.
     */
    @Operation(summary = "회원 조회", description = "")
    ResponseEntity<ServerResult<UserGetResponseDto>> getUser(
        // ...
    );
}