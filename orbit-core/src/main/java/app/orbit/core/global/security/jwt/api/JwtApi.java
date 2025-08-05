package app.orbit.core.global.security.jwt.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Token", description = "토큰 APIs")
public interface JwtApi {

    @Operation(summary = "토큰 재발급", description = "토큰을 재발급한다.")
    ResponseEntity<?> reissue(
        String token
    );
}