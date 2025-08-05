package app.orbit.core.domain.product.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 상품 판매 상태 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum ProductSaleStateType {

    /**
     * 판매 중
     */
    SALE("SALE", "판매 중"),

    /**
     * 판매 종료
     */
    SALE_CLOSED("SALE_CLOSED", "판매 종료");

    private final String code;
    private final String content;

    public Boolean isSale() {
        return this == SALE;
    }

    public Boolean isSaleClosed() {
        return this == SALE_CLOSED;
    }

    public Boolean is(ProductSaleStateType type) {
        return this == type;
    }
}