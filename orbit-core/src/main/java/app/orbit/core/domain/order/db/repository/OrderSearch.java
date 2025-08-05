package app.orbit.core.domain.order.db.repository;

import app.orbit.core.global.dto.ServerPayload;
import com.querydsl.core.types.dsl.BooleanExpression;
import java.io.Serializable;

/**
 * 주문 검색 클래스
 * @param search 주문 검색어
 * @param searchFilterType 주문 검색 필터 유형
 * @param stageSearchFilterType 주문 단계 검색 필터 유형
 */
public record OrderSearch(
    String search,
    OrderSearchFilterType searchFilterType,
    OrderStageSearchFilterType stageSearchFilterType
) implements ServerPayload, Serializable {

    /**
     * 주문 검색을 생성한다.
     */
    public static OrderSearch create(String search, String searchFilter, String stageSearchFilter) {
        return new OrderSearch(search, OrderSearchFilterType.getByCode(searchFilter), OrderStageSearchFilterType.getByCode(stageSearchFilter));
    }

    public BooleanExpression getOrderSearchFilterExpression() {
        if (this.searchFilterType == null) {
            return null;
        }

        return this.searchFilterType.apply(this.search);
    }

    public BooleanExpression getOrderStageSearchFilterExpression() {
        if (this.stageSearchFilterType == null) {
            return null;
        }

        return this.stageSearchFilterType.getExpression();
    }
}