package app.orbit.api.user.partner.domain.ticket.service.logic;

import app.orbit.api.user.partner.domain.ticket.payload.response.TicketListGetResponseDto;
import app.orbit.api.user.partner.domain.ticket.payload.response.TicketPathGetResponseDto;
import app.orbit.api.user.partner.domain.ticket.service.TicketApiService;
import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.partner.db.repository.PartnerQuery;
import app.orbit.core.domain.ticket.db.entity.Ticket;
import app.orbit.core.domain.ticket.service.TicketService;
import app.orbit.core.domain.ticket.db.repository.TicketQuery;
import app.orbit.core.global.dto.page.PageResult;
import app.orbit.core.global.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class TicketApiServiceLogic implements TicketApiService {
    private final PartnerQuery partnerQuery;
    private final TicketQuery ticketQuery;
    private final TicketService ticketService;

    @Override
    @Transactional(readOnly = true)
    public PageResult<TicketListGetResponseDto> getTicketList(Long productGroupId, String ticketSearch, String ticketSearchFilter, Pageable pageable) {
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByProductGroupId(productGroupId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMembership(SecurityUtils.getUserId());
        // 티켓 목록을 조회한다.
        Page<Ticket> tickets = ticketQuery.queryGetTicketsPageByProductGroupId(productGroupId, ticketSearch, ticketSearchFilter, pageable);

        return PageResult.create(TicketListGetResponseDto.createAll(tickets));
    }

    @Override
    @Transactional
    public TicketPathGetResponseDto changeTicketStateByUseCheck(Long productGroupId, String ticketCode) {
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByProductGroupId(productGroupId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMembership(SecurityUtils.getUserId());
        // 티켓 상태를 수정한다.
        Ticket ticket = ticketService.useTicket(ticketCode);

        return TicketPathGetResponseDto.create(ticket);
    }
}