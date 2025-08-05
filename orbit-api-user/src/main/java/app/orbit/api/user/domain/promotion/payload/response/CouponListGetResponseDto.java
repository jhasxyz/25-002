package app.orbit.api.user.domain.promotion.payload.response;

import app.orbit.core.domain.promotion.db.entity.Coupon;
import app.orbit.core.domain.promotion.db.entity.type.CouponDiscountTargetType;
import app.orbit.core.domain.promotion.db.entity.type.CouponDiscountType;
import app.orbit.core.domain.promotion.db.entity.type.CouponStateType;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 쿠폰 목록 조회 응답
 * @param usableCouponCount 사용 가능한 쿠폰 개수
 * @param unusableCouponCount 사용 불가능한 쿠폰 개수
 * @param usableCoupons 사용 가능한 쿠폰 목록
 * @param unusableCoupons 사용 불가능한 쿠폰 목록
 */
public record CouponListGetResponseDto(
    Integer usableCouponCount,
    Integer unusableCouponCount,
    List<CouponDto> usableCoupons,
    List<CouponDto> unusableCoupons
) implements ServerResponsePayload, Serializable {

    /**
     * 쿠폰 목록 조회 응답을 생성한다.
     */
    public static CouponListGetResponseDto create(List<Coupon> usableCoupons, List<Coupon> unusableCoupons) {
        if (usableCoupons.isEmpty()) {
            usableCoupons = new ArrayList<>();
        }

        return new CouponListGetResponseDto(
                usableCoupons.size(),
                unusableCoupons.size(),
                usableCoupons.stream().map(CouponDto::create).toList(),
                unusableCoupons.stream().map(CouponDto::create).toList()
        );
    }

    /**
     * 쿠폰
     * @param id 쿠폰 ID
     * @param name 쿠폰 프로모션 이름
     * @param number 쿠폰 프로모션 번호
     * @param discount 쿠폰 프로모션 할인
     * @param discountRule 쿠폰 프로모션 할인 기준
     * @param usableDateTime 쿠폰 프로모션 사용 기한 날짜
     * @param stateType 쿠폰 상태 유형
     * @param discountType 쿠폰 프로모션 할인 유형
     * @param discountTargetType 쿠폰 프로모션 할인 타겟 유형
     */
    public record CouponDto(
        Long id,
        String name,
        String number,
        Integer discount,
        Integer discountRule,
        LocalDateTime usableDateTime,
        CouponStateType stateType,
        CouponDiscountType discountType,
        CouponDiscountTargetType discountTargetType
    ) implements ServerResponsePayload, Serializable {

        /**
         * 쿠폰을 생성한다.
         */
        public static CouponDto create(Coupon coupon) {
            return new CouponDto(
                    coupon.getId(),
                    coupon.getCouponPromotion().getName(),
                    coupon.getCouponPromotion().getNumber(),
                    coupon.getCouponPromotion().getDiscount(),
                    coupon.getCouponPromotion().getDiscountRule(),
                    coupon.getUsableDateTime(),
                    coupon.getStateType(),
                    coupon.getCouponPromotion().getDiscountType(),
                    coupon.getCouponPromotion().getDiscountTargetType()
            );
        }
    }
}