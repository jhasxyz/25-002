package app.orbit.api.user.partner.domain.ticket.service;

import app.orbit.api.user.partner.domain.ticket.payload.response.TicketListGetResponseDto;
import app.orbit.api.user.partner.domain.ticket.payload.response.TicketPathGetResponseDto;
import app.orbit.core.global.dto.page.PageResult;
import org.springframework.data.domain.Pageable;

public interface TicketApiService {

    /**
     * 티켓 목록을 조회한다.
     * - 상품 그룹에 속한 티켓 목록을 조회한다.
     */
    PageResult<TicketListGetResponseDto> getTicketList(
        Long productGroupId,
        String ticketSearch,
        String ticketSearchFilter,
        Pageable pageable
    );

    /**
     * 티켓 상태를 수정한다.
     * - 상품 그룹에 속한 티켓 사용 시, 티켓 상태를 수정한다.
     */
    TicketPathGetResponseDto changeTicketStateByUseCheck(
        Long productGroupId,
        String ticketCode
    );
}