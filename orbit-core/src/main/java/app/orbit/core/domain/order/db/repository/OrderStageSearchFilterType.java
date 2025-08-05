package app.orbit.core.domain.order.db.repository;

import app.orbit.core.domain.order.db.entity.type.OrderStateType;
import com.querydsl.core.types.dsl.BooleanExpression;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import java.util.Arrays;
import static app.orbit.core.domain.order.db.entity.QOrder.order;

/**
 * 주문 단계 검색 필터 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum OrderStageSearchFilterType {

    /**
     * 주문 완료
     */
    ORDER_COMPLETED("ORDER_COMPLETED", "주문 완료", order.stateType.in(OrderStateType.PAY_COMPLETED, OrderStateType.CANCELED_BY_USER, OrderStateType.CANCELED_BY_PARTNER_USER));

    private final String code;
    private final String content;
    private final BooleanExpression expression;

    public static OrderStageSearchFilterType getByCode(String code) {
        return Arrays.stream(OrderStageSearchFilterType.values()).filter(type -> type.getCode().equals(code)).findAny().orElse(null);
    }
}