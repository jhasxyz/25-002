package app.orbit.core.domain.promotion.db.entity;

import app.orbit.core.domain.promotion.db.entity.type.CouponDiscountTargetType;
import app.orbit.core.domain.promotion.db.entity.type.CouponDiscountType;
import app.orbit.core.domain.promotion.exception.PromotionException;
import app.orbit.core.domain.promotion.exception.type.PromotionExceptionResultType;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.global.db.rds.entity.AbstractEntity;
import app.orbit.core.global.db.rds.meta.DomainEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 쿠폰 프로모션 클래스
 */
@Getter
@Entity
@Table(
    name = "coupon_promotion",
    indexes = {
        // @Index(name = "coupon_promotion_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "coupon_promotion_uk_1", columnNames = {"number"}),
        // @UniqueConstraint(name = "coupon_promotion_uk_2", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CouponPromotion extends AbstractEntity implements DomainEntity {

    /**
     * 쿠폰 프로모션 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 쿠폰 프로모션 이름
     */
    @Column(nullable = false)
    private String name;

    /**
     * 쿠폰 프로모션 번호
     */
    @Column(nullable = false)
    private String number;

    /**
     * 쿠폰 프로모션 재고
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "quantity", column = @Column(name = "stock_quantity", nullable = false)),
        @AttributeOverride(name = "quantityLeft", column = @Column(name = "stock_quantity_left", nullable = false)),
    })
    private CouponStock stock;

    /**
     * 쿠폰 프로모션 기간
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "startDateTime", column = @Column(name = "period_start_date_time", nullable = false)),
        @AttributeOverride(name = "stopDateTime", column = @Column(name = "period_stop_date_time", nullable = false)),
    })
    private CouponPromotionPeriod period;

    /**
     * 쿠폰 프로모션 할인
     * - 지정된 숫자만큼 할인할 수 있다. [정률, 정액]
     */
    @Column(nullable = true)
    private Integer discount;

    /**
     * 쿠폰 프로모션 할인 기준
     * - 지정된 금액 이상 결제 시, 쿠폰을 사용할 수 있다.
     */
    @Column(nullable = true)
    private Integer discountRule;

    /**
     * 쿠폰 프로모션 할인 날짜 기준
     * - 지정된 날짜 만큼 쿠폰을 사용할 수 있다.
     */
    @Column(nullable = true)
    private Integer discountDateRule;

    /**
     * 쿠폰 프로모션 할인 유형
     */
    @Enumerated(value = EnumType.STRING)
    private CouponDiscountType discountType;

    /**
     * 쿠폰 프로모션 할인 타겟 유형
     */
    @Enumerated(value = EnumType.STRING)
    private CouponDiscountTargetType discountTargetType;

    /**
     * 회원 [쿠폰 프로모션 관리자]
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    /**
     * 쿠폰 목록
     */
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "couponPromotion")
    private final List<Coupon> coupons = new ArrayList<>();

    /**
     * 쿠폰 프로모션을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public CouponPromotion(User user, String name, String number, CouponStock stock, CouponPromotionPeriod period, Integer discount, Integer discountRule, Integer discountDateRule, CouponDiscountType discountType, CouponDiscountTargetType discountTargetType) {
        this.user = user;
        this.name = name;
        this.number = number;
        this.stock = stock;
        this.period = period;
        this.discount = discount;
        this.discountRule = discountRule;
        this.discountDateRule = discountDateRule;
        this.discountType = discountType;
        this.discountTargetType = discountTargetType;
    }

    /**
     * 쿠폰 프로모션을 생성한다.
     */
    public static CouponPromotion create(User user, String name, String number, CouponStock stock, CouponPromotionPeriod period, Integer discount, Integer discountRule, Integer discountDateRule, CouponDiscountType discountType, CouponDiscountTargetType discountTargetType) {
        return CouponPromotion.builder()
                .user(user)
                .name(name)
                .number(number)
                .stock(stock)
                .period(period)
                .discount(discount)
                .discountRule(discountRule)
                .discountDateRule(discountDateRule)
                .discountType(discountType)
                .discountTargetType(discountTargetType)
                .build();
    }

    /**
     * 쿠폰을 발행한다.
     */
    public void issueCoupon() {
        this.stock.decreaseQuantityLeft();
    }

    /**
     * 쿠폰 할인 값을 검증한다.
     */
    public void validateCouponDiscountValue(Integer discountValue) {
        this.discountType.validateDiscountValue(discountValue);
    }

    /**
     * 쿠폰 발행 기간을 검증한다.
     */
    public void validateCouponIssuePeriod() {
        LocalDateTime current = LocalDateTime.now();

        if (!this.period.contains(current)) {
            throw new PromotionException(PromotionExceptionResultType.COUPON_ISSUE_PERIOD_NOT_MATCH);
        }
    }
}