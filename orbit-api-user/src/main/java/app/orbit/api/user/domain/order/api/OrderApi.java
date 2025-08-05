package app.orbit.api.user.domain.order.api;

import app.orbit.api.user.domain.order.payload.request.OrderStateChangeByOrderCancelRequestDto;
import app.orbit.api.user.domain.order.payload.request.OrderStateChangeByOrderCompleteRequestDto;
import app.orbit.api.user.domain.order.payload.request.OrderCreateRequestDto;
import app.orbit.api.user.domain.order.payload.response.*;
import app.orbit.core.global.api.ServerResult;
import app.orbit.core.global.dto.page.PageSliceResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Order", description = "주문 APIs")
@SecurityRequirement(name = "access-token")
public interface OrderApi {

    /**
     * 주문을 생성한다.
     */
    @Operation(summary = "주문 생성", description = "")
    ResponseEntity<ServerResult<OrderCreateResponseDto>> createOrder(
        OrderCreateRequestDto orderDto
    );

    /**
     * 주문을 조회한다.
     */
    @Operation(summary = "주문 조회", description = "")
    ResponseEntity<ServerResult<OrderGetResponseDto>> getOrder(
        String orderCode
    );

    /**
     * 주문 목록을 조회한다.
     * - 관람 기간이 지난 주문 목록을 조회한다.
     */
    @Operation(summary = "주문 목록 조회", description = "")
    ResponseEntity<ServerResult<PageSliceResult<OrderListGetResponseDto>>> getOrderList(
        Integer page,
        Integer pageSize
    );

    /**
     * 최근 주문을 조회한다.
     * - 관람 기간이 지나지 않은 최근 주문을 조회한다.
     */
    @Operation(summary = "최근 주문 조회", description = "")
    ResponseEntity<ServerResult<OrderGetResponseDto>> getRecentOrder(
        // ...
    );

    /**
     * 최근 주문 목록을 조회한다.
     * - 관람 기간이 지나지 않은 최근 주문 목록을 조회한다.
     */
    @Operation(summary = "최근 주문 목록 조회", description = "")
    ResponseEntity<ServerResult<PageSliceResult<OrderListGetResponseDto>>> getRecentOrderList(
        Integer page,
        Integer pageSize
    );

    /**
     * 주문 상태를 수정한다.
     * - 주문 완료 시, 관련된 값을 수정한다.
     */
    @Operation(summary = "주문 완료", description = "")
    ResponseEntity<ServerResult<OrderStateGetResponseDto>> changeOrderStateByOrderComplete(
        String orderCode,
        OrderStateChangeByOrderCompleteRequestDto orderDto
    );

    /**
     * 주문 상태를 수정한다.
     * - 주문 취소 시, 관련된 값을 수정한다.
     */
    @Operation(summary = "주문 취소", description = "")
    ResponseEntity<ServerResult<OrderStateGetResponseDto>> changeOrderStateByOrderCancel(
        String orderCode,
        OrderStateChangeByOrderCancelRequestDto orderDto
    );
}