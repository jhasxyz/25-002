package app.orbit.api.user.domain.ticket.api.logic;

import app.orbit.api.user.domain.ticket.api.TicketApi;
import app.orbit.api.user.domain.ticket.payload.response.TicketGetResponseDto;
import app.orbit.api.user.domain.ticket.payload.response.TicketListGetResponseDto;
import app.orbit.api.user.domain.ticket.service.TicketApiService;
import app.orbit.core.global.api.ServerResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = {"/api"})
public class TicketApiLogic implements TicketApi {
    private final TicketApiService ticketApiService;

    @Override
    @GetMapping(value = {"/tickets/{ticketCode}"})
    public ResponseEntity<ServerResult<TicketGetResponseDto>> getTicket(
        @PathVariable(required = true) String ticketCode
    ) {
        ServerResult<TicketGetResponseDto> result = ServerResult.ok(ticketApiService.getTicket(ticketCode));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/orders/{orderCode}/tickets"})
    public ResponseEntity<ServerResult<TicketListGetResponseDto>> getTicketList(
        @PathVariable(required = true) String orderCode
    ) {
        ServerResult<TicketListGetResponseDto> result = ServerResult.ok(ticketApiService.getTicketList(orderCode));

        return new ResponseEntity<>(result, result.status());
    }
}