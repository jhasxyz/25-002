package app.orbit.core.domain.product.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 상품 판매 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum ProductSaleType {

    /**
     * 유료 티켓
     */
    PRICE_TICKET("PRICE_TICKET", "유료 티켓"),

    /**
     * 무료 티켓
     */
    PRICE_FREE_TICKET("PRICE_FREE_TICKET", "무료 티켓");

    private final String code;
    private final String content;

    public Boolean isPriceTicket() {
        return this == PRICE_TICKET;
    }

    public Boolean isPriceFreeTicket() {
        return this == PRICE_FREE_TICKET;
    }

    public Boolean is(ProductSaleType type) {
        return this == type;
    }
}