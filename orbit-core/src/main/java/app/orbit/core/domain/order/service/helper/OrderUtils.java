package app.orbit.core.domain.order.service.helper;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import java.util.UUID;

/**
 * 주문 관련 유틸리티 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class OrderUtils {

    /**
     * 주문 코드를 생성한다.
     */
    public static String createOrderCode() {
        return UUID.randomUUID().toString();
    }

    /**
     * 주문 번호를 생성한다.
     * - orderId: 1 -> 000001 (6자리)
     * - orderId: 1000000 -> 1000000 (7자리)
     */
    public static String createOrderNumber(Long orderId) {
        int length = Math.max(6, String.valueOf(orderId).length());

        return String.format("R%0" + length + "d", orderId);
    }
}