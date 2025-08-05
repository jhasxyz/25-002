package app.orbit.api.domain.partner.api;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Partner", description = "파트너 APIs")
@SecurityRequirement(name = "access-token")
public interface PartnerApi {
    // ...
}