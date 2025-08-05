package app.orbit.core.global.security.login.payload.response;

import app.orbit.core.global.dto.response.ServerResponsePayload;
import app.orbit.core.global.security.jwt.payload.JwtAuthenticationDto;
import java.io.Serializable;
import java.util.Date;

public record UserLoginResponseDto(
    JwtAccessDto access,
    JwtAccessResetDto accessReset,
    Boolean isSuccess
) implements ServerResponsePayload, Serializable {

    public Boolean isSuccess() {
        return isSuccess;
    }

    public static UserLoginResponseDto create(Boolean isSuccess) {
        return new UserLoginResponseDto(null, null, isSuccess);
    }

    public static UserLoginResponseDto create(JwtAuthenticationDto authenticationDto, Boolean isSuccess) {
        return new UserLoginResponseDto(JwtAccessDto.create(authenticationDto.access()), JwtAccessResetDto.create(authenticationDto.accessReset()), isSuccess);
    }

    public record JwtAccessDto(
        String token,
        Date tokenExpiry
    ) implements Serializable {

        public static JwtAccessDto create(app.orbit.core.global.security.jwt.payload.JwtAccessDto accessDto) {
            return new JwtAccessDto(accessDto.token(), accessDto.tokenExpiry());
        }
    }

    public record JwtAccessResetDto(
        String token,
        Date tokenExpiry
    ) implements Serializable {

        public static JwtAccessResetDto create(app.orbit.core.global.security.jwt.payload.JwtAccessResetDto accessResetDto) {
            return new JwtAccessResetDto(accessResetDto.token(), accessResetDto.tokenExpiry());
        }
    }
}