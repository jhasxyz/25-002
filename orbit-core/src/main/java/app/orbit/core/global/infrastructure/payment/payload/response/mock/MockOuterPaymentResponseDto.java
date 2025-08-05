package app.orbit.core.global.infrastructure.payment.payload.response.mock;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * 임시 PG 결제 응답
 * @param key 결제 키
 * @param method 결제 수단
 * @param provider 결제 대행사
 * @param providerReceiptUrl 결제 대행사 영수증 URL
 * @param dateTime 결제 시점
 */
public record MockOuterPaymentResponseDto(
    String key,
    String method,
    String provider,
    String providerReceiptUrl,
    LocalDateTime dateTime
) implements ServerResponsePayload, Serializable {

    public static MockOuterPaymentResponseDto create(Order order) {
        return new MockOuterPaymentResponseDto(
                UUID.randomUUID().toString(),
                "간편결제",
                "토스페이",
                "https://dashboard.tosspayments.com/receipt/redirection?transactionId=xxx&ref=PX",
                LocalDateTime.now()
        );
    }
}