package app.orbit.core.global.security.jwt.payload.response;

import app.orbit.core.global.dto.response.ServerResponsePayload;
import app.orbit.core.global.security.jwt.payload.JwtAuthenticationDto;
import java.io.Serializable;
import java.util.Date;

public record JwtReissueResponseDto(
    JwtAccessDto access,
    JwtAccessResetDto accessReset,
    Boolean isSuccess
) implements ServerResponsePayload, Serializable {

    public Boolean isSuccess() {
        return isSuccess;
    }

    public static JwtReissueResponseDto create(Boolean isSuccess) {
        return new JwtReissueResponseDto(null, null, isSuccess);
    }

    public static JwtReissueResponseDto create(JwtAuthenticationDto authenticationDto, Boolean isSuccess) {
        return new JwtReissueResponseDto(JwtAccessDto.create(authenticationDto.access()), JwtAccessResetDto.create(authenticationDto.accessReset()), isSuccess);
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