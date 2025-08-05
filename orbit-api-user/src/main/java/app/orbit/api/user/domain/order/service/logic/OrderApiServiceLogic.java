package app.orbit.api.user.domain.order.service.logic;

import app.orbit.api.user.domain.order.payload.request.OrderStateChangeByOrderCancelRequestDto;
import app.orbit.api.user.domain.order.payload.request.OrderStateChangeByOrderCompleteRequestDto;
import app.orbit.api.user.domain.order.payload.request.OrderCreateRequestDto;
import app.orbit.api.user.domain.order.payload.response.*;
import app.orbit.api.user.domain.order.service.OrderApiService;
import app.orbit.core.domain.cart.db.entity.Cart;
import app.orbit.core.domain.cart.db.repository.CartQuery;
import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.service.OrderPaymentService;
import app.orbit.core.domain.order.service.OrderService;
import app.orbit.core.domain.order.db.repository.OrderQuery;
import app.orbit.core.domain.promotion.db.repository.CouponQuery;
import app.orbit.core.domain.ticket.db.repository.TicketQuery;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.repository.UserQuery;
import app.orbit.core.global.dto.page.PageSliceResult;
import app.orbit.core.global.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderApiServiceLogic implements OrderApiService {
    private final UserQuery userQuery;
    private final CartQuery cartQuery;
    private final CouponQuery couponQuery;
    private final TicketQuery ticketQuery;
    private final OrderQuery orderQuery;
    private final OrderService orderService;
    private final OrderPaymentService orderPaymentService;

    @Override
    @Transactional
    public OrderCreateResponseDto createOrder(OrderCreateRequestDto orderDto) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 로그인 회원의 장바구니를 조회한다.
        Cart cart = cartQuery.queryGetCartByCartId(orderDto.cartId());
        // 주문을 생성한다.
        Order order = (orderDto.hasCoupon())
                ? orderService.createOrder(cart, couponQuery.queryGetCouponByCouponId(orderDto.couponId())) // 쿠폰을 적용한 주문
                : orderService.createOrder(cart); // 쿠폰을 적용하지 않은 주문

        return OrderCreateResponseDto.create(order);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderGetResponseDto getOrder(String orderCode) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 로그인 회원의 주문을 조회한다.
        Order order = orderQuery.queryGetOrderByUserIdAndOrderCode(user.getId(), orderCode);

        return OrderGetResponseDto.create(order);
    }

    @Override
    @Transactional(readOnly = true)
    public PageSliceResult<OrderListGetResponseDto> getOrderList(Pageable pageable) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 로그인 회원의 주문 목록을 조회한다.
        Slice<Order> orders = orderQuery.queryGetOrdersPageSliceByUserId(user.getId(), pageable);
        Slice<OrderListGetResponseDto> orderResultDtos = orders.map(order -> OrderListGetResponseDto.create(order, ticketQuery.queryGetTicketsByOrderCode(order.getCode())));

        return PageSliceResult.create(orderResultDtos);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderGetResponseDto getRecentOrder() {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 로그인 회원의 최근 주문을 조회한다.
        Order order = orderQuery.queryGetRecentOrderByUserId(user.getId());

        return OrderGetResponseDto.create(order);
    }

    @Override
    @Transactional(readOnly = true)
    public PageSliceResult<OrderListGetResponseDto> getRecentOrderList(Pageable pageable) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 로그인 회원의 최근 주문 목록을 조회한다.
        Slice<Order> orders = orderQuery.queryGetRecentOrdersPageSliceByUserId(user.getId(), pageable);
        Slice<OrderListGetResponseDto> orderResultDtos = orders.map(order -> OrderListGetResponseDto.create(order, ticketQuery.queryGetTicketsByOrderCode(order.getCode())));

        return PageSliceResult.create(orderResultDtos);
    }

    @Override
    @Transactional
    public OrderStateGetResponseDto changeOrderStateByOrderComplete(OrderStateChangeByOrderCompleteRequestDto orderStateDto) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 로그인 회원의 주문을 조회한다.
        Order order = orderQuery.queryGetOrderByOrderCode(orderStateDto.code());

        order = (this.isOrderPaymentRequired(orderStateDto))
                ? orderPaymentService.pay(user, order, orderStateDto.paymentKey(), orderStateDto.paymentAmount()) // 결제가 필요한 주문
                : orderPaymentService.pay(user, order); // 결제가 필요하지 않은 주문

        return OrderStateGetResponseDto.create(order);
    }

    @Override
    @Transactional
    public OrderStateGetResponseDto changeOrderStateByOrderCancel(OrderStateChangeByOrderCancelRequestDto orderStateDto) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 로그인 회원의 주문을 취소한다.
        Order order = orderService.cancelOrder(user, orderStateDto.code());

        return OrderStateGetResponseDto.create(order);
    }

    private Boolean isOrderPaymentRequired(OrderStateChangeByOrderCompleteRequestDto orderStateDto) {
        return orderStateDto.paymentKey() != null && orderStateDto.paymentAmount() != null;
    }
}