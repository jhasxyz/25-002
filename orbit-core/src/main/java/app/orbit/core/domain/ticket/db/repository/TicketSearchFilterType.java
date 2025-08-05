package app.orbit.core.domain.ticket.db.repository;

import com.querydsl.core.types.dsl.BooleanExpression;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.lang.Nullable;
import java.util.Arrays;
import java.util.function.Function;
import static app.orbit.core.domain.user.db.entity.QUser.user;

/**
 * 티켓 검색 필터 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum TicketSearchFilterType {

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

    public static TicketSearchFilterType getByCode(String code) {
        return Arrays.stream(TicketSearchFilterType.values()).filter(type -> type.getCode().equals(code)).findAny().orElse(null);
    }

    public BooleanExpression apply(@Nullable String orderSearch) {
        return this.expression.apply(orderSearch);
    }
}