package app.orbit.api.user.domain.cart.payload.response;

import app.orbit.core.domain.cart.db.entity.Cart;
import app.orbit.core.domain.cart.db.entity.CartProduct;
import app.orbit.core.domain.cart.db.entity.CartProductOption;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.product.db.entity.type.ProductGroupStateType;
import app.orbit.core.domain.product.db.entity.type.ProductSaleType;
import app.orbit.core.global.db.rds.model.Picture;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * 장바구니 조회 응답
 * @param id 장바구니 ID
 * @param name 장바구니 이름
 * @param price 장바구니 상품 가격
 * @param quantity 장바구니 상품 수량
 * @param isPaymentRequired 장바구니 결제 필요 여부 [true: 결제창 위젯 호출]
 * @param productSaleType 상품 판매 유형
 * @param productGroup 상품 그룹
 * @param cartProducts 장바구니 상품 목록
 */
public record CartGetResponseDto(
    Long id,
    String name,
    Integer price,
    Integer quantity,
    Boolean isPaymentRequired,
    ProductSaleType productSaleType,
    ProductGroupDto productGroup,
    List<CartProductDto> cartProducts
) implements ServerResponsePayload, Serializable {

    /**
     * 장바구니 조회 응답을 생성한다.
     */
    public static CartGetResponseDto create(Cart cart) {
        return new CartGetResponseDto(
                cart.getId(),
                cart.getName(),
                cart.getProductPriceSum().intValue(),
                cart.getProductQuantitySum(),
                cart.isPaymentRequired(),
                cart.getCartProduct().getProduct().getSaleType(),
                ProductGroupDto.create(cart.getCartProduct().getProduct().getProductGroup()),
                CartProductDto.createAll(cart.getCartProducts())
        );
    }

    /**
     * 상품 그룹
     * @param id 상품 그룹 ID
     * @param placeName 상품 장소 이름
     * @param programName 상품 프로그램 이름
     * @param programPosterImage 상품 프로그램 포스터 이미지
     * @param programTime 상품 프로그램 시간
     * @param programPeriodStartAt 상품 프로그램 기간 시작 시점
     * @param programPeriodStopAt 상품 프로그램 기간 종료 시점
     * @param stateType 상품 그룹 상태 유형
     */
    public record ProductGroupDto(
        Long id,
        String placeName,
        String programName,
        String programPosterImage,
        Integer programTime,
        LocalDate programPeriodStartAt,
        LocalDate programPeriodStopAt,
        ProductGroupStateType stateType
    ) implements ServerResponsePayload, Serializable {

        /**
         * 상품 그룹을 생성한다.
         */
        public static ProductGroupDto create(ProductGroup productGroup) {
            return new ProductGroupDto(
                    productGroup.getId(),
                    productGroup.getProductPlace().getName(),
                    productGroup.getProductProgram().getName(),
                    Picture.getImage(productGroup.getProductProgramDetail().getPoster()),
                    productGroup.getProductProgram().getTime(),
                    productGroup.getProductProgram().getPeriod().getStartDate(),
                    productGroup.getProductProgram().getPeriod().getStopDate(),
                    productGroup.getStateType()
            );
        }
    }

    /**
     * 장바구니 상품
     * @param name 장바구니 상품 이름
     * @param price 장바구니 상품 가격 [(상품 가격 + 상품 옵션 가격) * 수량]
     * @param productPrice 장바구니 상품 가격
     * @param productOptionPrice 장바구니 상품 옵션 가격
     * @param quantity 장바구니 상품 수량
     * @param options 장바구니 상품 옵션 목록
     */
    public record CartProductDto(
        String name,
        Integer price,
        Integer productPrice,
        Integer productOptionPrice,
        Integer quantity,
        List<CartProductOptionDto> options
    ) implements ServerResponsePayload, Serializable {

        /**
         * 장바구니 상품을 생성한다.
         */
        public static CartProductDto create(CartProduct cartProduct) {
            return new CartProductDto(
                    cartProduct.getName(),
                    cartProduct.getPriceSum().intValue(),
                    cartProduct.getPrice().intValue(),
                    cartProduct.getOptionPriceSum().intValue(),
                    cartProduct.getQuantity(),
                    CartProductOptionDto.createAll(cartProduct.getCartProductOptions())
            );
        }

        /**
         * 장바구니 상품 목록을 생성한다.
         */
        public static List<CartProductDto> createAll(List<CartProduct> cartProducts) {
            return cartProducts.stream().map(CartProductDto::create).toList();
        }
    }

    /**
     * 장바구니 상품 옵션
     * @param name 옵션 그룹 이름
     * @param note 옵션 그룹 안내
     * @param notice 옵션 그룹 안내 공지
     * @param choice 옵션 선택
     * @param choicePrice 옵션 선택 가격
     */
    public record CartProductOptionDto(
        String name,
        String note,
        String notice,
        String choice,
        Integer choicePrice
    ) implements ServerResponsePayload, Serializable {

        /**
         * 장바구니 상품 옵션을 생성한다.
         */
        public static CartProductOptionDto create(CartProductOption cartProductOption) {
            return new CartProductOptionDto(
                    cartProductOption.getOption().getOptionGroup().getName(),
                    cartProductOption.getOption().getOptionGroup().getNote(),
                    cartProductOption.getOption().getOptionGroup().getNotice(),
                    cartProductOption.getChoice(),
                    cartProductOption.getChoicePrice().intValue()
            );
        }

        /**
         * 장바구니 상품 옵션 목록을 생성한다.
         */
        public static List<CartProductOptionDto> createAll(List<CartProductOption> cartProductOptions) {
            return cartProductOptions.stream().map(CartProductOptionDto::create).toList();
        }
    }
}