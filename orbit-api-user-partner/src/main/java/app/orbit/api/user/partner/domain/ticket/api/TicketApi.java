package app.orbit.api.user.partner.domain.ticket.api;

import app.orbit.api.user.partner.domain.ticket.payload.response.TicketListGetResponseDto;
import app.orbit.api.user.partner.domain.ticket.payload.response.TicketPathGetResponseDto;
import app.orbit.core.global.api.ServerResult;
import app.orbit.core.global.dto.page.PageResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Ticket", description = "티켓 APIs")
@SecurityRequirement(name = "access-token")
public interface TicketApi {

    /**
     * 티켓 목록을 조회한다.
     * - 주문 코드로 발급된 티켓 목록을 조회한다.
     */
    @Operation(summary = "티켓 목록 조회", description = "")
    ResponseEntity<ServerResult<PageResult<TicketListGetResponseDto>>> getTicketList(
        Long productGroupId,
        String ticketSearch,
        String ticketSearchFilter,
        Integer page,
        Integer pageSize
    );

    /**
     * 티켓 상태를 수정한다.
     * - 상품 그룹에 속한 티켓 사용 시, 티켓 상태를 수정한다.
     */
    @Operation(summary = "티켓 상태 수정", description = "")
    ResponseEntity<ServerResult<TicketPathGetResponseDto>> changeTicketStateByUseCheck(
        String ticketCode,
        Long productGroupId
    );
}