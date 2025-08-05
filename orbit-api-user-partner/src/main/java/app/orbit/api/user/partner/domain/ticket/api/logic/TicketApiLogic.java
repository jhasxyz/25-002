package app.orbit.api.user.partner.domain.ticket.api.logic;

import app.orbit.api.user.partner.domain.ticket.api.TicketApi;
import app.orbit.api.user.partner.domain.ticket.payload.response.TicketListGetResponseDto;
import app.orbit.api.user.partner.domain.ticket.payload.response.TicketPathGetResponseDto;
import app.orbit.api.user.partner.domain.ticket.service.TicketApiService;
import app.orbit.core.global.api.ServerResult;
import app.orbit.core.global.dto.page.PageResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = {"/api"})
public class TicketApiLogic implements TicketApi {
    private final TicketApiService ticketApiService;

    @Override
    @GetMapping(value = {"/tickets"})
    public ResponseEntity<ServerResult<PageResult<TicketListGetResponseDto>>> getTicketList(
        @RequestParam(required = true) Long productGroupId,
        @RequestParam(required = true) String ticketSearch,
        @RequestParam(required = true) String ticketSearchFilter,
        @RequestParam(required = true) Integer page,
        @RequestParam(required = true) Integer pageSize
    ) {
        ServerResult<PageResult<TicketListGetResponseDto>> result = ServerResult.ok(ticketApiService.getTicketList(productGroupId, ticketSearch, ticketSearchFilter, PageRequest.of(page, pageSize)));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @PatchMapping(value = {"/tickets/{ticketCode}/state"})
    public ResponseEntity<ServerResult<TicketPathGetResponseDto>> changeTicketStateByUseCheck(
        @PathVariable(required = true) String ticketCode,
        @RequestParam(required = true) Long productGroupId
    ) {
        ServerResult<TicketPathGetResponseDto> result = ServerResult.ok(ticketApiService.changeTicketStateByUseCheck(productGroupId, ticketCode));

        return new ResponseEntity<>(result, result.status());
    }
}