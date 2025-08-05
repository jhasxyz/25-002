package app.orbit.core.domain.ticket.db.repository;

import app.orbit.core.global.dto.ServerPayload;
import com.querydsl.core.types.dsl.BooleanExpression;
import java.io.Serializable;

/**
 * 티켓 검색 클래스
 * @param search 티켓 검색어
 * @param searchFilterType 티켓 검색 필터 유형
 */
public record TicketSearch(
    String search,
    TicketSearchFilterType searchFilterType
) implements ServerPayload, Serializable {

    /**
     * 티켓 검색을 생성한다.
     */
    public static TicketSearch create(String search, String searchFilter) {
        return new TicketSearch(search, TicketSearchFilterType.getByCode(searchFilter));
    }

    public BooleanExpression getTicketSearchFilterExpression() {
        if (this.searchFilterType == null) {
            return null;
        }

        return this.searchFilterType.apply(this.search);
    }
}