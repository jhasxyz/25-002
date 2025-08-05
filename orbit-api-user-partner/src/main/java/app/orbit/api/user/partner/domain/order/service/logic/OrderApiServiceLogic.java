package app.orbit.api.user.partner.domain.order.service.logic;

import app.orbit.api.user.partner.domain.order.payload.response.OrderGetResponseDto;
import app.orbit.api.user.partner.domain.order.payload.response.OrderListGetResponseDto;
import app.orbit.api.user.partner.domain.order.payload.response.OrderStateGetResponseDto;
import app.orbit.api.user.partner.domain.order.service.OrderApiService;
import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.service.OrderService;
import app.orbit.core.domain.order.db.repository.OrderQuery;
import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.partner.db.repository.PartnerQuery;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.repository.UserQuery;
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
public class OrderApiServiceLogic implements OrderApiService {
    private final UserQuery userQuery;
    private final PartnerQuery partnerQuery;
    private final OrderQuery orderQuery;
    private final OrderService orderService;

    @Override
    @Transactional(readOnly = true)
    public OrderGetResponseDto getOrder(Long productGroupId, String orderCode) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByProductGroupId(productGroupId);
        // 로그인 회원의 파트너 회원 여부를 확인한다.
        partner.validateIsPartnerUser(user.getId());
        // 주문을 조회한다.
        Order order = orderQuery.queryGetOrderByOrderCode(orderCode);

        return OrderGetResponseDto.create(order);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResult<OrderListGetResponseDto> getOrderList(Long productGroupId, String orderSearch, String orderSearchFilter, String orderStageSearchFilter, Pageable pageable) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByProductGroupId(productGroupId);
        // 로그인 회원의 파트너 회원 여부를 확인한다.
        partner.validateIsPartnerUser(user.getId());
        // 주문 목록을 조회한다.
        Page<Order> orders = orderQuery.queryGetOrdersPage(productGroupId, orderSearch, orderSearchFilter, orderStageSearchFilter, pageable);
        Page<OrderListGetResponseDto> orderListResultDtos = orders.map(OrderListGetResponseDto::create);

        return PageResult.create(orderListResultDtos);
    }

    @Override
    @Transactional
    public OrderStateGetResponseDto changeOrderStateByOrderCancel(Long productGroupId, String orderCode) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByProductGroupId(productGroupId);
        // 로그인 회원의 파트너 회원 여부를 확인한다.
        partner.validateIsPartnerUser(user.getId());
        // 주문을 조회한다.
        Order order = orderQuery.queryGetOrderByOrderCode(orderCode);
        // 주문을 취소 처리한다.
        orderService.cancelOrder(order.getCode());

        return OrderStateGetResponseDto.create(order);
    }
}