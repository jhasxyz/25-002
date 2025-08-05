package app.orbit.core.domain.promotion.db.entity;

import app.orbit.core.global.db.rds.meta.DomainEntityValue;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * 쿠폰 프로모션 기간 클래스
 */
@Getter
@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CouponPromotionPeriod implements DomainEntityValue {

    /**
     * 쿠폰 발행 시작 시점
     */
    private LocalDateTime startDateTime;

    /**
     * 쿠폰 발행 마감 시점
     */
    private LocalDateTime stopDateTime;

    /**
     * 쿠폰 프로모션 기간을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public CouponPromotionPeriod(LocalDateTime startDateTime, LocalDateTime stopDateTime) {
        this.startDateTime = startDateTime;
        this.stopDateTime = stopDateTime;
    }

    /**
     * 쿠폰 프로모션 기간을 생성한다.
     */
    public static CouponPromotionPeriod create(LocalDateTime startDateTime, LocalDateTime stopDateTime) {
        return CouponPromotionPeriod.builder()
                .startDateTime(startDateTime)
                .stopDateTime(stopDateTime)
                .build();
    }

    /**
     * 쿠폰을 발행할 수 있는지 확인한다.
     * - 쿠폰 발행 시작 시점과 동일한 시간 또는 이후 시간
     * - 쿠폰 발행 마감 시점과 동일한 시간 또는 이전 시간
     */
    public Boolean contains(LocalDateTime dateTime) {
        return (dateTime.equals(this.startDateTime) || dateTime.isAfter(this.startDateTime)) && (dateTime.equals(this.stopDateTime) || dateTime.isBefore(this.stopDateTime));
    }
}