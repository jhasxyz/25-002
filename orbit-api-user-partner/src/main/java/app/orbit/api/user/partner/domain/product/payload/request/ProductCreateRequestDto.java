package app.orbit.api.user.partner.domain.product.payload.request;

import app.orbit.core.domain.product.db.entity.type.ProductSaleType;
import app.orbit.core.domain.product.db.factory.payload.ProductCreateDto;
import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;

/**
 * 상품 생성 요청
 * @param name 상품 이름
 * @param note 상품 안내
 * @param notice 상품 안내 공지
 * @param price 상품 가격
 * @param quantity 상품 수량
 * @param orderQuantityLimit 상품 주문 수량 제한
 * @param saleType 상품 판매 유형
 */
public record ProductCreateRequestDto(
    String name,
    String note,
    String notice,
    Integer price,
    Integer quantity,
    Integer orderQuantityLimit,
    ProductSaleType saleType
) implements ServerRequestPayload, Serializable {

    public ProductCreateDto toProductCreateDto() {
        return new ProductCreateDto(this.name, this.note, this.notice, this.price, this.quantity, this.orderQuantityLimit, this.saleType);
    }
}