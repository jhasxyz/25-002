package app.orbit.core.domain.product.db.factory.payload;

import app.orbit.core.domain.product.db.entity.type.ProductSaleType;
import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;

/**
 * 상품 생성 클래스
 * @param name 상품 이름
 * @param note 상품 안내
 * @param notice 상품 안내 공지
 * @param price 상품 가격
 * @param quantity 상품 수량
 * @param orderQuantityLimit 상품 주문 수량 제한
 * @param saleType 상품 판매 유형
 */
public record ProductCreateDto(
    String name,
    String note,
    String notice,
    Integer price,
    Integer quantity,
    Integer orderQuantityLimit,
    ProductSaleType saleType
) implements ServerPayload, Serializable {
    // ...
}