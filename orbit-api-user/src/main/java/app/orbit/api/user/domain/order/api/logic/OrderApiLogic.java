package app.orbit.api.user.domain.order.api.logic;

import app.orbit.api.user.domain.order.api.OrderApi;
import app.orbit.api.user.domain.order.payload.request.OrderStateChangeByOrderCancelRequestDto;
import app.orbit.api.user.domain.order.payload.request.OrderStateChangeByOrderCompleteRequestDto;
import app.orbit.api.user.domain.order.payload.request.OrderCreateRequestDto;
import app.orbit.api.user.domain.order.payload.response.*;
import app.orbit.api.user.domain.order.service.OrderApiService;
import app.orbit.core.global.api.ServerResult;
import app.orbit.core.global.dto.page.PageSliceResult;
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
    @PostMapping(value = {"/orders"})
    public ResponseEntity<ServerResult<OrderCreateResponseDto>> createOrder(
        @RequestBody(required = true) OrderCreateRequestDto orderDto
    ) {
        ServerResult<OrderCreateResponseDto> result = ServerResult.ok(orderApiService.createOrder(orderDto));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/orders/{orderCode}"})
    public ResponseEntity<ServerResult<OrderGetResponseDto>> getOrder(
        @PathVariable(required = true) String orderCode
    ) {
        ServerResult<OrderGetResponseDto> result = ServerResult.ok(orderApiService.getOrder(orderCode));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/orders"})
    public ResponseEntity<ServerResult<PageSliceResult<OrderListGetResponseDto>>> getOrderList(
        @RequestParam(required = true) Integer page,
        @RequestParam(required = true) Integer pageSize
    ) {
        ServerResult<PageSliceResult<OrderListGetResponseDto>> result = ServerResult.ok(orderApiService.getOrderList(PageRequest.of(page, pageSize)));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/orders/recent"})
    public ResponseEntity<ServerResult<OrderGetResponseDto>> getRecentOrder(
        // ...
    ) {
        ServerResult<OrderGetResponseDto> result = ServerResult.ok(orderApiService.getRecentOrder());

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/orders/recents"})
    public ResponseEntity<ServerResult<PageSliceResult<OrderListGetResponseDto>>> getRecentOrderList(
        @RequestParam(required = true) Integer page,
        @RequestParam(required = true) Integer pageSize
    ) {
        ServerResult<PageSliceResult<OrderListGetResponseDto>> result = ServerResult.ok(orderApiService.getRecentOrderList(PageRequest.of(page, pageSize)));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @PatchMapping(value = {"/orders/{orderCode}/completion"})
    public ResponseEntity<ServerResult<OrderStateGetResponseDto>> changeOrderStateByOrderComplete(
        @PathVariable(required = true) String orderCode,
        @RequestBody(required = true) OrderStateChangeByOrderCompleteRequestDto orderDto
    ) {
        ServerResult<OrderStateGetResponseDto> result = ServerResult.ok(orderApiService.changeOrderStateByOrderComplete(orderDto));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @PatchMapping(value = {"/orders/{orderCode}/cancellation"})
    public ResponseEntity<ServerResult<OrderStateGetResponseDto>> changeOrderStateByOrderCancel(
        @PathVariable(required = true) String orderCode,
        @RequestBody(required = true) OrderStateChangeByOrderCancelRequestDto orderDto
    ) {
        ServerResult<OrderStateGetResponseDto> result = ServerResult.ok(orderApiService.changeOrderStateByOrderCancel(orderDto));

        return new ResponseEntity<>(result, result.status());
    }
}