package app.orbit.core.global.infrastructure.payment.payload.response;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 결제 정산
 */
public record OuterPaymentSettlementResponseDto(
    String mId, // 상점 ID
    String orderId, // 주문 ID
    String orderName, // 주문 이름
    String paymentKey, // 결제 키
    String transactionKey, // 거래 키
    String currency, // 결제 통화 [KRW(원화)를 사용한다.]
    String method, // 결제 수단 [카드, 간편결제만 사용한다.]
    Long amount, // 결제 금액
    Long supplyAmount, // 결제 수수료의 공급가액
    Long payOutAmount, // 지급 금액 [결제 금액(amount) - 수수료(fee)]
    Long interestFee, // 할부 수수료 금액
    Long vat, // 결제 수수료의 부가세
    List<OuterPaymentSettlementFeeDto> fees, // 결제 수수료 목록
    LocalDate soldDate, // 정산 매출 시점 [지급 금액을 정산하는 기준 시점 (계약에 따라 다름. 일정산: 결제일, 주정산: 매주 일요일, 월정산: 매월 마지막 날)]
    LocalDate paidOutDate, // 정산 지급 시점 [지급 금액을 상점에 지급하는 기준 시점 (계약에 따라 다름. 정산 매출 시점+n일)]
    LocalDateTime approvedAt // 거래 승인 시점
) implements Serializable {
    // ...
}