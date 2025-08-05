package app.orbit.core.global.infrastructure.payment.client.mock;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.global.infrastructure.payment.payload.request.mock.MockOuterPaymentCancelRequestDto;
import app.orbit.core.global.infrastructure.payment.payload.request.mock.MockOuterPaymentRequestDto;
import app.orbit.core.global.infrastructure.payment.payload.response.mock.MockOuterPaymentResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 임시 PG 결제 클라이언트
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class MockOuterPaymentClient {

    /**
     * 결제 & 결제 승인
     */
    public MockOuterPaymentResponseDto pay(Order order, MockOuterPaymentRequestDto outerPaymentDto) {
        return MockOuterPaymentResponseDto.create(order);
    }

    /**
     * 결제 취소
     */
    public MockOuterPaymentResponseDto payCancel(MockOuterPaymentCancelRequestDto outerPaymentDto) {
        return null;
    }
}