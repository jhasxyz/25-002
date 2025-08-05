package app.orbit.core.domain.order.db.entity;

import app.orbit.core.global.db.rds.meta.DomainEntityValue;
import app.orbit.core.global.infrastructure.payment.payload.response.OuterPaymentResponseDto;
import app.orbit.core.global.infrastructure.payment.payload.response.mock.MockOuterPaymentResponseDto;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 주문 결제 대행 클래스
 */
@Getter
@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OrderPaymentGateway implements DomainEntityValue {

    /**
     * 주문 결제 대행 키
     */
    private String key;

    /**
     * 주문 결제 대행 방식 [PG 결제 승인 이후 수정]
     */
    private String method;

    /**
     * 주문 결제 대행 공급사 [PG 결제 승인 이후 수정]
     */
    private String provider;

    /**
     * 주문 결제 대행 영수증 [PG 결제 승인 이후 수정]
     */
    private String receipt;

    /**
     * 주문 결제 대행을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public OrderPaymentGateway(String key, String method, String provider, String receipt) {
        this.key = key;
        this.method = method;
        this.provider = provider;
        this.receipt = receipt;
    }

    /**
     * 주문 결제 대행을 생성한다.
     * - 주문을 생성될 때 기본 값으로 지정한 후, PG 결제가 승인될 때 결제 응답 값으로 수정한다.
     */
    public static OrderPaymentGateway create() {
        return OrderPaymentGateway.builder()
                .key("")
                .method("")
                .provider("")
                .receipt("")
                .build();
    }

    /**
     * 주문 결제 대행을 생성한다.
     * - 주문을 생성될 때 기본 값으로 지정한 후, PG 결제가 승인될 때 결제 응답 값으로 수정한다.
     */
    public static OrderPaymentGateway create(OuterPaymentResponseDto outerPaymentDto) {
        return OrderPaymentGateway.builder()
                .key(outerPaymentDto.paymentKey())
                .method(outerPaymentDto.method())
                .provider(outerPaymentDto.getProvider())
                .receipt(outerPaymentDto.receipt().url())
                .build();
    }

    /**
     * 주문 결제 대행을 생성한다.
     * - 회원이 주문을 요청하면 기본 값으로 생성한 후, PG 결제가 승인될 때 결제 응답 값으로 수정한다.
     */
    public static OrderPaymentGateway create(MockOuterPaymentResponseDto outerPaymentDto) {
        return OrderPaymentGateway.builder()
                .key(outerPaymentDto.key())
                .method(outerPaymentDto.method())
                .provider(outerPaymentDto.provider())
                .receipt(outerPaymentDto.providerReceiptUrl())
                .build();
    }
}