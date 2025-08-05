package app.orbit.api.user.partner.domain.ticket.payload.response;

import app.orbit.core.domain.ticket.db.entity.Ticket;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;

/**
 * 티켓 경로 조회 응답
 * @param id 티켓 ID
 */
public record TicketPathGetResponseDto(
    Long id
) implements ServerResponsePayload, Serializable {

    /**
     * 티켓 경로 조회 응답을 생성한다.
     */
    public static TicketPathGetResponseDto create(Ticket ticket) {
        return new TicketPathGetResponseDto(
                ticket.getId()
        );
    }
}