package app.orbit.api.user.domain.ticket.service.logic;

import app.orbit.api.user.domain.ticket.payload.response.TicketGetResponseDto;
import app.orbit.api.user.domain.ticket.payload.response.TicketListGetResponseDto;
import app.orbit.api.user.domain.ticket.service.TicketApiService;
import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.repository.OrderQuery;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.ticket.db.entity.Ticket;
import app.orbit.core.domain.ticket.db.repository.TicketQuery;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.repository.UserQuery;
import app.orbit.core.global.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TicketApiServiceLogic implements TicketApiService {
    private final UserQuery userQuery;
    private final OrderQuery orderQuery;
    private final TicketQuery ticketQuery;

    @Override
    @Transactional(readOnly = true)
    public TicketGetResponseDto getTicket(String ticketCode) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 티켓을 조회한다.
        Ticket ticket = ticketQuery.queryGetTicketByUserIdAndTicketCode(user.getId(), ticketCode);

        return TicketGetResponseDto.create(ticket);
    }

    @Override
    @Transactional(readOnly = true)
    public TicketListGetResponseDto getTicketList(String orderCode) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 로그인 회원의 주문을 조회한다.
        Order order = orderQuery.queryGetOrderByUserIdAndOrderCode(user.getId(), orderCode);
        // 상품 그룹을 조회한다.
        ProductGroup productGroup = order.getProductGroup();
        // 티켓 목록을 조회한다.
        List<Ticket> tickets = ticketQuery.queryGetTicketsByOrderCode(orderCode);

        return TicketListGetResponseDto.create(order, tickets);
    }
}