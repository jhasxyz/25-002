package app.orbit.core.global.infrastructure.payment.payload.response;

import app.orbit.core.AppStatic;
import java.io.Serializable;
import java.time.ZonedDateTime;
import java.util.List;

/**
 * 결제 정보
 */
public record OuterPaymentResponseDto(
    String version, // API 버전
    String type, // 결제 유형 [NORMAL(일반결제)만 사용한다.]
    String mId, // 상점 ID
    String orderId, // 주문 ID
    String orderName, // 주문 이름
    String paymentKey, // 결제 키
    String lastTransactionKey, // 마지막 거래의 키
    String country, // 결제 국가 [KR(대한민국)을 사용한다.]
    String currency, // 결제 통화 [KRW(원화)를 사용한다.]
    String method, // 결제 수단 [카드, 간편결제만 사용한다.]
    String status, // 결제 상태
    Long totalAmount, // 결제 금액
    Long suppliedAmount, // 공급 가액
    Long balanceAmount, // 취소할 수 있는 금액(잔고)
    Long taxFreeAmount, // 결제 금액 중 면세 금액
    Long taxExemptionAmount, // 결제 금액 중 과세 제외 금액
    Long vat, // 부가세
    Boolean useEscrow, // 에스크로 사용여부
    Boolean cultureExpense, // 문화비 지출 여부 [계좌이체, 가상계좌 결제에만 사용된다.]
    Boolean isPartialCancelable, // 부분 취소 가능 여부
    OuterPaymentCardDto card, // 카드 결제
    OuterPaymentCardPromotionDto discount, // 카드 결제 프로모션
    OuterPaymentEasyPayDto easyPay, // 간편 결제
    OuterPaymentCheckoutDto checkout, // 결제창 정보
    OuterPaymentReceiptDto receipt, // 거래 영수증 정보
    OuterPaymentFailureDto failure, // 결제 실패 정보
    List<OuterPaymentCancelDto> cancels, // 결제 취소 목록
    ZonedDateTime requestedAt, // 결제 요청 시점
    ZonedDateTime approvedAt // 결제 승인 시점
) implements Serializable {
    
    public String getProvider() {
        if (this.method.equals(AppStatic.CARD_PAYMENT)) {
            return this.card.issuerCode();
        } else if (this.method.equals(AppStatic.EASYPAY_PAYMENT)) {
            return this.easyPay.provider();
        }

        return "";
    }
}