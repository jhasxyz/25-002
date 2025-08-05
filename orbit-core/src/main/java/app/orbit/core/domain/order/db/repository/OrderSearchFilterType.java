package app.orbit.core.domain.order.db.repository;

import com.querydsl.core.types.dsl.BooleanExpression;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.lang.Nullable;
import java.util.Arrays;
import java.util.function.Function;
import static app.orbit.core.domain.user.db.entity.QUser.user;

/**
 * 주문 검색 필터 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum OrderSearchFilterType {

    /**
     * 주문자 이름
     */
    ORDERER_NAME("ORDERER_NAME", "주문자 이름", user.profile.name::contains),

    /**
     * 주문자 전화 번호
     */
    ORDERER_PHONE_NUMBER("ORDERER_PHONE_NUMBER", "주문자 전화 번호", user.profile.phone.number::contains);

    private final String code;
    private final String content;
    private final Function<String, BooleanExpression> expression;

    public static OrderSearchFilterType getByCode(String code) {
        return Arrays.stream(OrderSearchFilterType.values()).filter(type -> type.getCode().equals(code)).findAny().orElse(null);
    }

    public BooleanExpression apply(@Nullable String orderSearch) {
        return this.expression.apply(orderSearch);
    }
}