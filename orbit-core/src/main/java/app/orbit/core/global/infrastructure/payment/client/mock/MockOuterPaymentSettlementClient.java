package app.orbit.core.global.infrastructure.payment.client.mock;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 임시 PG 결제 정산 클라이언트
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class MockOuterPaymentSettlementClient {

    /**
     * 결제 정산 목록 조회
     */
    public void get() {

    }
}