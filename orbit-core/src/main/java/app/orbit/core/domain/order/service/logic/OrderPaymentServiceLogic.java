package app.orbit.core.domain.order.service.logic;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.entity.OrderPaymentGateway;
import app.orbit.core.domain.order.db.OrderValidator;
import app.orbit.core.domain.order.service.OrderPaymentService;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.global.db.rds.model.Money;
import app.orbit.core.global.infrastructure.payment.client.mock.MockOuterPaymentClient;
import app.orbit.core.global.infrastructure.payment.payload.request.mock.MockOuterPaymentCancelRequestDto;
import app.orbit.core.global.infrastructure.payment.payload.request.mock.MockOuterPaymentRequestDto;
import app.orbit.core.global.infrastructure.payment.payload.response.mock.MockOuterPaymentResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 주문 결제 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OrderPaymentServiceLogic implements OrderPaymentService {
    private final OrderValidator orderValidator;
    private final MockOuterPaymentClient outerPaymentClient;

    @Override
    @Transactional
    public Order pay(User user, Order order) {
        order.updateByOrderCompleted(user, orderValidator);

        return order;
    }

    @Override
    @Transactional
    public Order pay(User user, Order order, String paymentKey, Integer paymentAmount) {
        orderValidator.validateOrderUser(user, order);
        orderValidator.validateOrderIsSame(order, Money.create(paymentAmount));

        // OuterPaymentResponseDto outerPaymentResponseDto = outerPaymentConfirmClient.execute(OuterPaymentConfirmRequestDto.create(order.getCode(), paymentKey, paymentAmount));
        // order.updateByOrderCompleted(OrderPaymentGateway.create(outerPaymentResponseDto), outerPaymentResponseDto.approvedAt().toLocalDateTime(), orderValidator);

        MockOuterPaymentResponseDto outerPaymentResponseDto = outerPaymentClient.pay(order, MockOuterPaymentRequestDto.create(order.getCode(), paymentKey, paymentAmount));
        order.updateByOrderCompleted(OrderPaymentGateway.create(outerPaymentResponseDto), outerPaymentResponseDto.dateTime(), orderValidator);

        return order;
    }

    @Override
    @Transactional
    public Order payCancel(Order order, String paymentKey, String paymentCancelReason) {
        // outerPaymentCancelClient.execute(order.getCode(), paymentKey, new OuterPaymentCancelRequestDto(paymentCancelReason));
        MockOuterPaymentResponseDto outerPaymentResponseDto = outerPaymentClient.payCancel(MockOuterPaymentCancelRequestDto.create(paymentCancelReason));

        return order;
    }
}