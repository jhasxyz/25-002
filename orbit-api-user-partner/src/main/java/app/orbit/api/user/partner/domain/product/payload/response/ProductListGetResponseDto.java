package app.orbit.api.user.partner.domain.product.payload.response;

import app.orbit.core.domain.product.db.entity.Product;
import app.orbit.core.domain.product.db.entity.type.ProductSaleStateType;
import app.orbit.core.domain.product.db.entity.type.ProductSaleStockStateType;
import app.orbit.core.domain.product.db.entity.type.ProductSaleType;
import app.orbit.core.domain.product.db.entity.type.ProductStateType;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;
import java.util.List;

/**
 * 상품 조회 응답
 * @param id 상품 ID
 * @param name 상품 이름
 * @param note 상품 안내
 * @param notice 상품 안내 공지
 * @param price 상품 가격
 * @param quantity 상품 수량
 * @param quantityLeft 상품 잔여 수량
 * @param orderQuantityLimit 상품 주문 수량 제한
 * @param stateType 상품 상태 유형
 * @param saleType 상품 판매 유형
 * @param saleStateType 상품 판매 상태 유형
 * @param saleStockStateType 상품 판매 재고 상태 유형
 */
public record ProductListGetResponseDto(
    Long id,
    String name,
    String note,
    String notice,
    Integer price,
    Integer quantity,
    Integer quantityLeft,
    Integer orderQuantityLimit,
    ProductStateType stateType,
    ProductSaleType saleType,
    ProductSaleStateType saleStateType,
    ProductSaleStockStateType saleStockStateType
) implements ServerResponsePayload, Serializable {

    /**
     * 상품 조회 응답을 생성한다.
     */
    public static ProductListGetResponseDto create(Product product) {
        return new ProductListGetResponseDto(
                product.getId(),
                product.getName(),
                product.getNote(),
                product.getNotice(),
                product.getPrice().intValue(),
                product.getQuantity(),
                product.getCurrentQuantityLeft(),
                product.getOrderQuantityLimit(),
                product.getStateType(),
                product.getSaleType(),
                product.getSaleStateType(),
                product.getSaleStockStateType()
        );
    }

    /**
     * 상품 조회 응답 목록을 생성한다.
     */
    public static List<ProductListGetResponseDto> createAll(List<Product> products) {
        return products.stream().map(ProductListGetResponseDto::create).toList();
    }
}