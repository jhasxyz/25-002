package app.orbit.core.domain.product.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.lang.NonNull;

/**
 * 상품 판매 재고 상태 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum ProductSaleStockStateType {

    /**
     * 보유
     */
    IN_STOCK("IN_STOCK", "보유", 1.0),

    /**
     * 소량 보유
     */
    IN_SMALL_STOCK("IN_SMALL_STOCK", "소량 보유", 0.3),

    /**
     * 소진
     */
    SOLD_OUT("SOLD_OUT", "소진", 0.0);

    private final String code;
    private final String content;
    private final Double threshold;

    public Boolean isInStock() {
        return this == IN_STOCK;
    }

    public Boolean isInSmallStock() {
        return this == IN_SMALL_STOCK;
    }

    public Boolean isSoldOut() {
        return this == SOLD_OUT;
    }

    public Boolean is(ProductSaleStockStateType type) {
        return this == type;
    }

    /**
     * 재고 상태 유형 값을 가져온다.
     * @param quantity 수량 [공급 수량]
     * @param orderQuantity 주문 수량 [현재까지 주문된 수량]
     */
    public static ProductSaleStockStateType get(@NonNull Integer quantity, @NonNull Integer orderQuantity) {
        if (quantity <= 0) {
            return SOLD_OUT;
        }

        // quantity(100매), orderQuantity(70매)일 때, ratio = 0.3이므로 소량 보유 상태가 된다.
        double ratio = (double) (quantity - orderQuantity) / quantity;

        if (ratio <= SOLD_OUT.threshold) {
            return SOLD_OUT;
        } else if (ratio <= IN_SMALL_STOCK.threshold) {
            return IN_SMALL_STOCK;
        } else {
            return IN_STOCK;
        }
    }
}