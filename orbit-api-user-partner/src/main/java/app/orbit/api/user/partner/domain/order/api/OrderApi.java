package app.orbit.api.user.partner.domain.order.api;

import app.orbit.api.user.partner.domain.order.payload.response.OrderGetResponseDto;
import app.orbit.api.user.partner.domain.order.payload.response.OrderListGetResponseDto;
import app.orbit.api.user.partner.domain.order.payload.response.OrderStateGetResponseDto;
import app.orbit.core.global.api.ServerResult;
import app.orbit.core.global.dto.page.PageResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Order", description = "주문 APIs")
@SecurityRequirement(name = "access-token")
public interface OrderApi {

    /**
     * 주문을 조회한다.
     */
    @Operation(summary = "주문 조회", description = "")
    ResponseEntity<ServerResult<OrderGetResponseDto>> getOrder(
        String orderCode,
        Long productGroupId
    );

    /**
     * 주문 목록을 조회한다.
     */
    @Operation(summary = "주문 목록 조회", description = "")
    ResponseEntity<ServerResult<PageResult<OrderListGetResponseDto>>> getOrderList(
        Long productGroupId,
        String orderSearch,
        String orderSearchFilter,
        String orderStageSearchFilter,
        Integer page,
        Integer pageSize
    );

    /**
     * 주문 상태를 수정한다.
     * - 주문 취소 시, 관련된 값을 수정한다.
     */
    @Operation(summary = "주문 취소", description = "")
    ResponseEntity<ServerResult<OrderStateGetResponseDto>> changeOrderStateByOrderCancel(
        String orderCode,
        Long productGroupId
    );
}