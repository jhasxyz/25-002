package app.orbit.api.user.partner.domain.order.service;

import app.orbit.api.user.partner.domain.order.payload.response.OrderGetResponseDto;
import app.orbit.api.user.partner.domain.order.payload.response.OrderListGetResponseDto;
import app.orbit.api.user.partner.domain.order.payload.response.OrderStateGetResponseDto;
import app.orbit.core.global.dto.page.PageResult;
import org.springframework.data.domain.Pageable;

public interface OrderApiService {

    /**
     * 주문을 조회한다.
     */
    OrderGetResponseDto getOrder(
        Long productGroupId,
        String orderCode
    );

    /**
     * 주문 목록을 조회한다.
     */
    PageResult<OrderListGetResponseDto> getOrderList(
        Long productGroupId,
        String orderSearch,
        String orderSearchFilter,
        String orderStageSearchFilter,
        Pageable pageable
    );

    /**
     * 주문 상태를 수정한다.
     * - 주문 취소 시, 관련된 값을 수정한다.
     */
    OrderStateGetResponseDto changeOrderStateByOrderCancel(
        Long productGroupId,
        String orderCode
    );
}