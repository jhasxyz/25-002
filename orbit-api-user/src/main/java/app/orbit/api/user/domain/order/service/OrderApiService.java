package app.orbit.api.user.domain.order.service;

import app.orbit.api.user.domain.order.payload.request.OrderStateChangeByOrderCancelRequestDto;
import app.orbit.api.user.domain.order.payload.request.OrderStateChangeByOrderCompleteRequestDto;
import app.orbit.api.user.domain.order.payload.request.OrderCreateRequestDto;
import app.orbit.api.user.domain.order.payload.response.*;
import app.orbit.core.global.dto.page.PageSliceResult;
import org.springframework.data.domain.Pageable;

public interface OrderApiService {

    /**
     * 주문을 생성한다.
     */
    OrderCreateResponseDto createOrder(
        OrderCreateRequestDto orderDto
    );

    /**
     * 주문을 조회한다.
     */
    OrderGetResponseDto getOrder(
        String orderCode
    );

    /**
     * 주문 목록을 조회한다.
     * - 관람 기간이 지난 주문 목록을 조회한다.
     */
    PageSliceResult<OrderListGetResponseDto> getOrderList(
        Pageable pageable
    );

    /**
     * 최근 주문을 조회한다.
     * - 관람 기간이 지나지 않은 최근 주문을 조회한다.
     */
    OrderGetResponseDto getRecentOrder(
        // ...
    );

    /**
     * 최근 주문 목록을 조회한다.
     * - 관람 기간이 지나지 않은 최근 주문 목록을 조회한다.
     */
    PageSliceResult<OrderListGetResponseDto> getRecentOrderList(
        Pageable pageable
    );

    /**
     * 주문 상태를 수정한다.
     * - 주문 완료 시, 관련된 값을 수정한다.
     */
    OrderStateGetResponseDto changeOrderStateByOrderComplete(
        OrderStateChangeByOrderCompleteRequestDto orderDto
    );

    /**
     * 주문 상태를 수정한다.
     * - 주문 취소 시, 관련된 값을 수정한다.
     */
    OrderStateGetResponseDto changeOrderStateByOrderCancel(
        OrderStateChangeByOrderCancelRequestDto orderDto
    );
}