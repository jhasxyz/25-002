package app.orbit.api.user.partner.domain.order.api.logic;

import app.orbit.api.user.partner.domain.order.api.OrderApi;
import app.orbit.api.user.partner.domain.order.payload.response.OrderGetResponseDto;
import app.orbit.api.user.partner.domain.order.payload.response.OrderListGetResponseDto;
import app.orbit.api.user.partner.domain.order.payload.response.OrderStateGetResponseDto;
import app.orbit.api.user.partner.domain.order.service.OrderApiService;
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
public class OrderApiLogic implements OrderApi {
    private final OrderApiService orderApiService;

    @Override
    @GetMapping(value = {"/orders/{orderCode}"})
    public ResponseEntity<ServerResult<OrderGetResponseDto>> getOrder(
        @PathVariable(required = true) String orderCode,
        @RequestParam(required = true) Long productGroupId
    ) {
        ServerResult<OrderGetResponseDto> result = ServerResult.ok(orderApiService.getOrder(productGroupId, orderCode));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/orders"})
    public ResponseEntity<ServerResult<PageResult<OrderListGetResponseDto>>> getOrderList(
        @RequestParam(required = true) Long productGroupId,
        @RequestParam(required = false) String orderSearch,
        @RequestParam(required = false) String orderSearchFilter,
        @RequestParam(required = false) String orderStageSearchFilter,
        @RequestParam(required = true) Integer page,
        @RequestParam(required = true) Integer pageSize
    ) {
        ServerResult<PageResult<OrderListGetResponseDto>> result = ServerResult.ok(orderApiService.getOrderList(productGroupId, orderSearch, orderSearchFilter, orderStageSearchFilter, PageRequest.of(page, pageSize)));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @PatchMapping(value = {"/orders/{orderCode}/cancellation"})
    public ResponseEntity<ServerResult<OrderStateGetResponseDto>> changeOrderStateByOrderCancel(
        @PathVariable(required = true) String orderCode,
        @RequestParam(required = true) Long productGroupId
    ) {
        ServerResult<OrderStateGetResponseDto> result = ServerResult.ok(orderApiService.changeOrderStateByOrderCancel(productGroupId, orderCode));

        return new ResponseEntity<>(result, result.status());
    }
}