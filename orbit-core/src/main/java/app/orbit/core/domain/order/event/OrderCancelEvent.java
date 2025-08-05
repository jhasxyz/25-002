package app.orbit.core.domain.order.event;

import app.orbit.core.domain.order.db.entity.type.OrderStateType;
import app.orbit.core.global.event.Event;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

/**
 * 주문 취소 이벤트 클래스
 */
@Getter
public class OrderCancelEvent extends Event {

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
     * 주문 결제 키
     */
    private final String orderPaymentGatewayKey;

    /**
     * 주문 결제 방식
     */
    private final String orderPaymentGatewayMethod;

    /**
     * 주문 상태 유형
     */
    private final OrderStateType orderStateType;
    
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
     * 쿠폰 ID
     */
    private final Long couponId;

    /**
     * 쿠폰 사용 여부
     */
    private final Boolean isCouponUsed;

    /**
     * 상품 ID
     */
    private final Long productId;

    /**
     * 주문 취소 이벤트를 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public OrderCancelEvent(Long orderId, String orderCode, String orderName, String orderNumber, String orderPaymentGatewayKey, String orderPaymentGatewayMethod, OrderStateType orderStateType, Long userId, String userName, String userProfileName, String userProfileEmail, Long couponId, Boolean isCouponUsed, Long productId) {
        this.orderId = orderId;
        this.orderCode = orderCode;
        this.orderName = orderName;
        this.orderNumber = orderNumber;
        this.orderPaymentGatewayKey = orderPaymentGatewayKey;
        this.orderPaymentGatewayMethod = orderPaymentGatewayMethod;
        this.orderStateType = orderStateType;
        this.userId = userId;
        this.userName = userName;
        this.userProfileName = userProfileName;
        this.userProfileEmail = userProfileEmail;
        this.couponId = couponId;
        this.isCouponUsed = isCouponUsed;
        this.productId = productId;
    }

    /**
     * 주문 취소 이벤트를 생성한다.
     */
    public static OrderCancelEvent create(Long orderId, String orderCode, String orderName, String orderNumber, String orderPaymentGatewayKey, String orderPaymentGatewayMethod, OrderStateType orderStateType, Long userId, String userName, String userProfileName, String userProfileEmail, Long couponId, Boolean isCouponUsed, Long productId) {
        return OrderCancelEvent.builder()
                .orderId(orderId)
                .orderCode(orderCode)
                .orderName(orderName)
                .orderNumber(orderNumber)
                .orderPaymentGatewayKey(orderPaymentGatewayKey)
                .orderPaymentGatewayMethod(orderPaymentGatewayMethod)
                .orderStateType(orderStateType)
                .userId(userId)
                .userName(userName)
                .userProfileName(userProfileName)
                .userProfileEmail(userProfileEmail)
                .couponId(couponId)
                .isCouponUsed(isCouponUsed)
                .productId(productId)
                .build();
    }
}