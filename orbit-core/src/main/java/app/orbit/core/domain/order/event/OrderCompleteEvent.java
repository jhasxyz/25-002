package app.orbit.core.domain.order.event;

import app.orbit.core.global.event.Event;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

/**
 * 주문 완료 이벤트 클래스
 */
@Getter
public class OrderCompleteEvent extends Event {

    /**
     * 주문 ID
     */
    private final Long orderId;

    /**
     * 주문 코드
     */
    private final String orderCode;

    /**
     * 주문 이름
     */
    private final String orderName;

    /**
     * 주문 번호
     */
    private final String orderNumber;

    /**
     * 주문 결제 대행 키
     */
    private final String orderPaymentGatewayKey;

    /**
     * 주문 결제 대행 수단
     */
    private final String orderPaymentGatewayMethod;

    /**
     * 주문 결제 금액
     */
    private final Integer orderPaymentAmount;

    /**
     * 주문 결제 상품 금액
     */
    private final Integer orderPaymentProductAmount;

    /**
     * 주문 결제 상품 할인 금액
     */
    private final Integer orderPaymentProductDiscountAmount;
    
    /**
     * 회원 ID
     */
    private final Long userId;

    /**
     * 회원 이름
     */
    private final String userName;

    /**
     * 회원 프로필 이름
     */
    private final String userProfileName;

    /**
     * 회원 프로필 이메일
     */
    private final String userProfileEmail;

    /**
     * 상품 ID
     */
    private final Long productId;

    /**
     * 주문 완료 이벤트를 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public OrderCompleteEvent(Long orderId, String orderCode, String orderName, String orderNumber, String orderPaymentGatewayKey, String orderPaymentGatewayMethod, Integer orderPaymentAmount, Integer orderPaymentProductAmount, Integer orderPaymentProductDiscountAmount, Long userId, String userName, String userProfileName, String userProfileEmail, Long productId) {
        this.orderId = orderId;
        this.orderCode = orderCode;
        this.orderName = orderName;
        this.orderNumber = orderNumber;
        this.orderPaymentGatewayKey = orderPaymentGatewayKey;
        this.orderPaymentGatewayMethod = orderPaymentGatewayMethod;
        this.orderPaymentAmount = orderPaymentAmount;
        this.orderPaymentProductAmount = orderPaymentProductAmount;
        this.orderPaymentProductDiscountAmount = orderPaymentProductDiscountAmount;
        this.userId = userId;
        this.userName = userName;
        this.userProfileName = userProfileName;
        this.userProfileEmail = userProfileEmail;
        this.productId = productId;
    }

    /**
     * 주문 완료 이벤트를 생성한다.
     */
    public static OrderCompleteEvent create(Long orderId, String orderCode, String orderName, String orderNumber, String orderPaymentGatewayKey, String orderPaymentGatewayMethod, Integer orderPaymentAmount, Integer orderPaymentProductAmount, Integer orderPaymentProductDiscountAmount, Long userId, String userName, String userProfileName, String userProfileEmail, Long productId) {
        return OrderCompleteEvent.builder()
                .orderId(orderId)
                .orderCode(orderCode)
                .orderName(orderName)
                .orderNumber(orderNumber)
                .orderPaymentGatewayKey(orderPaymentGatewayKey)
                .orderPaymentGatewayMethod(orderPaymentGatewayMethod)
                .orderPaymentAmount(orderPaymentAmount)
                .orderPaymentProductAmount(orderPaymentProductAmount)
                .orderPaymentProductDiscountAmount(orderPaymentProductDiscountAmount)
                .userId(userId)
                .userName(userName)
                .userProfileName(userProfileName)
                .userProfileEmail(userProfileEmail)
                .productId(productId)
                .build();
    }
}