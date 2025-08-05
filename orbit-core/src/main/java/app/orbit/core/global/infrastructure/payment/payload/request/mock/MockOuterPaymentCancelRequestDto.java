package app.orbit.core.global.infrastructure.payment.payload.request.mock;

import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;

public record MockOuterPaymentCancelRequestDto(
    String cancelReason
) implements ServerRequestPayload, Serializable {

    public static MockOuterPaymentCancelRequestDto create(String cancelReason) {
        return new MockOuterPaymentCancelRequestDto(
                cancelReason
        );
    }
}