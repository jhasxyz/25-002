package app.orbit.core.global.infrastructure.aws.ses.payload.domain;

import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;

public record PartnerCreateMailDto(
    UserDto user,
    PartnerDto partner
) implements ServerPayload, Serializable {

    public static PartnerCreateMailDto create(String userName, String userProfileName, String userProfileEmail, String partnerProfileName, String partnerProfileEmail) {
        return new PartnerCreateMailDto(
                UserDto.create(userName, userProfileName, userProfileEmail),
                PartnerDto.create(partnerProfileName, partnerProfileEmail)
        );
    }

    public record UserDto(
        String name,
        String profileName,
        String profileEmail
    ) implements ServerPayload, Serializable {

        public static UserDto create(String name, String profileName, String profileEmail) {
            return new UserDto(name, profileName, profileEmail);
        }
    }

    public record PartnerDto(
        String profileName,
        String profileEmail
    ) implements ServerPayload, Serializable {

        public static PartnerDto create(String profileName, String profileEmail) {
            return new PartnerDto(profileName, profileEmail);
        }
    }
}