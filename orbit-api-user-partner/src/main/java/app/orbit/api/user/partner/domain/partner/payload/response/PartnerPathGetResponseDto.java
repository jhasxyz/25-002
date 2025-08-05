package app.orbit.api.user.partner.domain.partner.payload.response;

import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;

/**
 * 파트너 경로 조회 응답
 * @param id 파트너 ID
 */
public record PartnerPathGetResponseDto(
    Long id
) implements ServerResponsePayload, Serializable {

    /**
     * 파트너 경로 조회 응답을 생성한다.
     */
    public static PartnerPathGetResponseDto create(Partner partner) {
        return new PartnerPathGetResponseDto(
                partner.getId()
        );
    }
}