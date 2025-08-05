package app.orbit.api.user.domain.ticket.service;

import app.orbit.api.user.domain.ticket.payload.response.TicketGetResponseDto;
import app.orbit.api.user.domain.ticket.payload.response.TicketListGetResponseDto;

public interface TicketApiService {

    /**
     * 티켓을 조회한다.
     * - 티켓 코드로 티켓을 조회한다.
     */
    TicketGetResponseDto getTicket(
        String ticketCode
    );

    /**
     * 티켓 목록을 조회한다.
     * - 주문 코드로 발급된 티켓 목록을 조회한다.
     */
    TicketListGetResponseDto getTicketList(
        String orderCode
    );
}