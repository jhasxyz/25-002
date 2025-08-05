package app.orbit.api.user.partner.domain.product.payload.response;

import app.orbit.core.domain.product.db.entity.Option;
import app.orbit.core.domain.product.db.entity.OptionGroup;
import app.orbit.core.domain.product.db.entity.Product;
import app.orbit.core.domain.product.db.entity.ProductOptionGroup;
import app.orbit.core.domain.product.db.entity.type.*;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;
import java.util.List;

/**
 * 상품 옵션 그룹 적용 조회 응답
 * @param product 상품
 * @param optionGroups 옵션 그룹 목록
 */
public record ProductOptionGroupApplicationListGetResponseDto(
    ProductDto product,
    List<OptionGroupDto> optionGroups
) implements ServerResponsePayload, Serializable {

    /**
     * 상품 옵션 그룹 조회 응답을 생성한다.
     */
    public static ProductOptionGroupApplicationListGetResponseDto create(Product product) {
        List<OptionGroup> optionGroups = product.getProductOptionGroups().stream().map(ProductOptionGroup::getOptionGroup).toList();

        return new ProductOptionGroupApplicationListGetResponseDto(
                ProductDto.create(product),
                OptionGroupDto.createAll(optionGroups)
        );
    }

    /**
     * 상품 옵션 그룹 조회 응답 목록을 생성한다.
     */
    public static List<ProductOptionGroupApplicationListGetResponseDto> createAll(List<Product> products) {
        return products.stream().map(ProductOptionGroupApplicationListGetResponseDto::create).toList();
    }

    /**
     * 상품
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
    public record ProductDto(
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
         * 상품을 생성한다.
         */
        public static ProductDto create(Product product) {
            return new ProductDto(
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
         * 상품 목록을 생성한다.
         */
        public static List<ProductDto> createAll(List<Product> products) {
            return products.stream().map(ProductDto::create).toList();
        }
    }

    /**
     * 옵션 그룹
     * @param id 옵션 그룹 ID
     * @param name 옵션 그룹 이름
     * @param note 옵션 그룹 안내
     * @param notice 옵션 그룹 안내 공지
     * @param type 옵션 그룹 유형
     * @param options 옵션 목록
     */
    public record OptionGroupDto(
        Long id,
        String name,
        String note,
        String notice,
        OptionGroupType type,
        List<OptionDto> options
    ) implements ServerResponsePayload, Serializable {

        /**
         * 옵션 그룹을 생성한다.
         */
        public static OptionGroupDto create(OptionGroup optionGroup) {
            List<OptionDto> options = optionGroup.getOptions().stream().map(OptionDto::create).toList();

            return new OptionGroupDto(
                    optionGroup.getId(),
                    optionGroup.getName(),
                    optionGroup.getNote(),
                    optionGroup.getNotice(),
                    optionGroup.getType(),
                    options
            );
        }

        /**
         * 옵션 그룹 목록을 생성한다.
         */
        public static List<OptionGroupDto> createAll(List<OptionGroup> optionGroups) {
            return optionGroups.stream().map(OptionGroupDto::create).toList();
        }
    }

    /**
     * 옵션
     * @param id 옵션 ID
     * @param name 옵션 이름
     * @param price 옵션 가격
     */
    public record OptionDto(
        Long id,
        String name,
        Integer price
    ) implements ServerResponsePayload, Serializable {

        /**
         * 옵션을 생성한다.
         */
        public static OptionDto create(Option option) {
            return new OptionDto(
                    option.getId(),
                    option.getName(),
                    option.getPrice().intValue()
            );
        }

        /**
         * 옵션 목록을 생성한다.
         */
        public static List<OptionDto> createAll(List<Option> options) {
            return options.stream().map(OptionDto::create).toList();
        }
    }
}