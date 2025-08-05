package app.orbit.core.global.infrastructure.aws.ses.payload.domain;

import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;

public record UserCreateMailDto(
    String name,
    String profileName,
    String profileEmail
) implements ServerPayload, Serializable {

    public static UserCreateMailDto create(String name, String profileName, String profileEmail) {
        return new UserCreateMailDto(name, profileName, profileEmail);
    }
}