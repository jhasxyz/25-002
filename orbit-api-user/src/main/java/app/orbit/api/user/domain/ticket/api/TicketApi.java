package app.orbit.api.user.domain.ticket.api;

import app.orbit.api.user.domain.ticket.payload.response.TicketGetResponseDto;
import app.orbit.api.user.domain.ticket.payload.response.TicketListGetResponseDto;
import app.orbit.core.global.api.ServerResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Ticket", description = "티켓 APIs")
@SecurityRequirement(name = "access-token")
public interface TicketApi {

    /**
     * 티켓을 조회한다.
     * - 티켓 코드로 티켓을 조회한다.
     */
    @Operation(summary = "티켓 조회", description = "")
    ResponseEntity<ServerResult<TicketGetResponseDto>> getTicket(
        String ticketCode
    );

    /**
     * 티켓 목록을 조회한다.
     * - 주문 코드로 발급된 티켓 목록을 조회한다.
     */
    @Operation(summary = "티켓 목록 조회", description = "")
    ResponseEntity<ServerResult<TicketListGetResponseDto>> getTicketList(
        String orderCode
    );
}