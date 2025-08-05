package app.orbit.core.domain.ticket.db.repository;

import app.orbit.core.domain.ticket.db.entity.type.TicketStateType;
import com.querydsl.core.types.dsl.BooleanExpression;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import java.util.Arrays;
import static app.orbit.core.domain.ticket.db.entity.QTicket.ticket;

/**
 * 티켓 단계 검색 필터 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum TicketStageSearchFilterType {

    /**
     * 티켓 발급
     */
    TICKET_ISSUED("TICKET_ISSUED", "티켓 발급", ticket.stateType.in(TicketStateType.USED, TicketStateType.ORDER_COMPLETED)),

    /**
     * 티켓 발급 취소
     */
    TICKET_ISSUE_CANCELED("TICKET_ISSUE_CANCELED", "티켓 발급 취소", ticket.stateType.in(TicketStateType.ORDER_CANCELED));

    private final String code;
    private final String content;
    private final BooleanExpression expression;

    public static TicketStageSearchFilterType getByCode(String code) {
        return Arrays.stream(TicketStageSearchFilterType.values()).filter(type -> type.getCode().equals(code)).findAny().orElse(null);
    }
}