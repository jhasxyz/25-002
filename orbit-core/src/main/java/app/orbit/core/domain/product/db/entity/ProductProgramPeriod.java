package app.orbit.core.domain.product.db.entity;

import app.orbit.core.global.db.rds.meta.DomainEntityValue;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

/**
 * 상품 프로그램 기간 클래스
 */
@Getter
@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ProductProgramPeriod implements DomainEntityValue {

    /**
     * 상품 프로그램 기간 시작 시점
     */
    private LocalDate startDate;

    /**
     * 상품 프로그램 기간 마감 시점
     */
    private LocalDate stopDate;

    /**
     * 상품 프로그램 기간을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public ProductProgramPeriod(LocalDate startDate, LocalDate stopDate) {
        this.startDate = startDate;
        this.stopDate = stopDate;
    }

    /**
     * 상품 프로그램 기간을 생성한다.
     */
    public static ProductProgramPeriod create(LocalDate startDate, LocalDate stopDate) {
        return ProductProgramPeriod.builder()
                .startDate(startDate)
                .stopDate(stopDate)
                .build();
    }

    /**
     * 상품 프로그램 기간 생성 여부를 확인한다.
     */
    public Boolean isEntityCreated() {
        return this.startDate != null && this.stopDate != null;
    }
}