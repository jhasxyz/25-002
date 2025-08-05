package app.orbit.api.user.domain.order.payload.response;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.entity.OrderProduct;
import app.orbit.core.domain.order.db.entity.OrderProductOption;
import app.orbit.core.domain.order.db.entity.type.OrderStateType;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.product.db.entity.type.ProductGroupStateType;
import app.orbit.core.domain.product.db.entity.type.ProductGroupType;
import app.orbit.core.global.db.rds.model.Picture;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 주문 조회 응답
 * @param id 주문 ID
 * @param code 주문 코드
 * @param name 주문 이름
 * @param number 주문 번호
 * @param paymentMethod 주문 결제 수단
 * @param paymentReceipt 주문 결제 영수증
 * @param paymentProvider 주문 결제 제공자
 * @param paymentCouponName 주문 결제 쿠폰 이름
 * @param paymentCouponNumber 주문 결제 쿠폰 번호
 * @param paymentAmount 주문 결제 금액
 * @param paymentProductAmount 주문 결제 상품 금액
 * @param paymentProductDiscountAmount 주문 결제 상품 할인 금액
 * @param isPaymentRefundable 주문 결제 환불 가능 여부
 * @param payDateTime 주문 결제 시점
 * @param paymentRefundableDate 주문 결제 환불 가능 시점
 * @param stateType 주문 상태 유형
 * @param productGroup 상품 그룹
 * @param orderProducts 주문 상품 목록
 */
public record OrderGetResponseDto(
    Long id,
    String code,
    String name,
    String number,
    String paymentMethod,
    String paymentReceipt,
    String paymentProvider,
    String paymentCouponName,
    String paymentCouponNumber,
    Integer paymentAmount,
    Integer paymentProductAmount,
    Integer paymentProductDiscountAmount,
    Boolean isPaymentRefundable,
    LocalDate paymentRefundableDate,
    LocalDateTime payDateTime,
    OrderStateType stateType,
    ProductGroupDto productGroup,
    List<OrderProductDto> orderProducts
) implements ServerResponsePayload, Serializable {

    /**
     * 주문 조회 응답을 생성한다.
     */
    public static OrderGetResponseDto create(Order order) {
        return new OrderGetResponseDto(
                order.getId(),
                order.getCode(),
                order.getName(),
                order.getNumber(),
                order.getPaymentGateway().getMethod(),
                order.getPaymentGateway().getReceipt(),
                order.getPaymentGateway().getProvider(),
                order.getCoupon().getCouponPromotion().getName(),
                order.getCoupon().getCouponPromotion().getNumber(),
                order.getPayment().getAmount().intValue(),
                order.getPayment().getProductAmount().intValue(),
                order.getPayment().getProductDiscountAmount().intValue(),
                order.isRefundable(),
                order.getRefundableDate(),
                order.getPayDateTime(),
                order.getStateType(),
                ProductGroupDto.create(order.getProductGroup()),
                OrderProductDto.createAll(order.getOrderProducts())
        );
    }

    /**
     * 상품 그룹
     * @param id 상품 그룹 ID
     * @param placeName 상품 장소 이름
     * @param programName 상품 프로그램 이름
     * @param programPosterImage 상품 프로그램 포스터 이미지
     * @param programTime 상품 프로그램 시간
     * @param programPeriodStartDate 상품 프로그램 기간 시작 시점
     * @param programPeriodStopDate 상품 프로그램 기간 종료 시점
     * @param type 상품 그룹 유형
     * @param stateType 상품 그룹 상태 유형
     */
    public record ProductGroupDto(
        Long id,
        String placeName,
        String programName,
        String programPosterImage,
        Integer programTime,
        LocalDate programPeriodStartDate,
        LocalDate programPeriodStopDate,
        ProductGroupType type,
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
                    productGroup.getType(),
                    productGroup.getStateType()
            );
        }
    }

    /**
     * 주문 상품
     * @param name 주문 상품 이름
     * @param price 주문 상품 가격 [(상품 가격 + 상품 옵션 가격) * 수량]
     * @param productPrice 주문 상품 가격
     * @param productOptionPrice 주문 상품 옵션 가격
     * @param quantity 주문 상품 수량
     * @param options 주문 상품 옵션 목록
     */
    public record OrderProductDto(
        String name,
        Integer price,
        Integer productPrice,
        Integer productOptionPrice,
        Integer quantity,
        List<OrderProductOptionDto> options
    ) implements ServerResponsePayload, Serializable {

        /**
         * 주문 상품을 생성한다.
         */
        public static OrderProductDto create(OrderProduct orderProduct) {
            return new OrderProductDto(
                    orderProduct.getName(),
                    orderProduct.getPriceSum().intValue(),
                    orderProduct.getPrice().intValue(),
                    orderProduct.getQuantity(),
                    orderProduct.getOptionPriceSum().intValue(),
                    OrderProductOptionDto.createAll(orderProduct.getOrderProductOptions())
            );
        }

        /**
         * 주문 상품 목록을 생성한다.
         */
        public static List<OrderProductDto> createAll(List<OrderProduct> orderProducts) {
            return orderProducts.stream().map(OrderProductDto::create).toList();
        }
    }

    /**
     * 주문 상품 옵션
     * @param name 옵션 그룹 이름
     * @param note 옵션 그룹 안내
     * @param notice 옵션 그룹 안내 공지
     * @param choice 옵션 선택
     * @param choicePrice 옵션 선택 가격
     */
    public record OrderProductOptionDto(
        String name,
        String note,
        String notice,
        String choice,
        Integer choicePrice
    ) implements ServerResponsePayload, Serializable {

        /**
         * 주문 상품 옵션을 생성한다.
         */
        public static OrderProductOptionDto create(OrderProductOption orderProductOption) {
            return new OrderProductOptionDto(
                    orderProductOption.getOption().getOptionGroup().getName(),
                    orderProductOption.getOption().getOptionGroup().getNote(),
                    orderProductOption.getOption().getOptionGroup().getNotice(),
                    orderProductOption.getChoice(),
                    orderProductOption.getChoicePrice().intValue()
            );
        }

        /**
         * 주문 상품 옵션 목록을 생성한다.
         */
        public static List<OrderProductOptionDto> createAll(List<OrderProductOption> orderProductOptions) {
            return orderProductOptions.stream().map(OrderProductOptionDto::create).toList();
        }
    }
}