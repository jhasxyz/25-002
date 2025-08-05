package app.orbit.api.user.partner.domain.promotion.payload.request;

import app.orbit.core.domain.promotion.db.entity.type.CouponDiscountTargetType;
import app.orbit.core.domain.promotion.db.entity.type.CouponDiscountType;
import app.orbit.core.domain.promotion.db.factory.payload.CouponPromotionCreateDto;
import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 쿠폰 프로모션 생성 요청
 * @param name 쿠폰 프로모션 이름
 * @param number 쿠폰 프로모션 번호
 * @param discount 쿠폰 프로모션 할인
 * @param discountRule 쿠폰 프로모션 할인 기준
 * @param discountDateRule 쿠폰 프로모션 할인 날짜 기준
 * @param stockQuantity 쿠폰 프로모션 재고 수량
 * @param periodStartDateTime 쿠폰 프로모션 발행 시작 시점
 * @param periodStopDateTime 쿠폰 프로모션 발행 마감 시점
 * @param discountType 쿠폰 프로모션 할인 유형
 * @param discountTargetType 쿠폰 프로모션 할인 타겟 유형
 */
public record CouponPromotionCreateRequestDto(
    String name,
    String number,
    Integer discount,
    Integer discountRule,
    Integer discountDateRule,
    Integer stockQuantity,
    LocalDateTime periodStartDateTime,
    LocalDateTime periodStopDateTime,
    CouponDiscountType discountType,
    CouponDiscountTargetType discountTargetType
) implements ServerRequestPayload, Serializable {

    public CouponPromotionCreateDto toCouponPromotionCreateDto() {
        return new CouponPromotionCreateDto(this.name, this.number, this.discount, this.discountRule, this.discountDateRule, this.stockQuantity, this.periodStartDateTime, this.periodStopDateTime, this.discountType, this.discountTargetType);
    }
}