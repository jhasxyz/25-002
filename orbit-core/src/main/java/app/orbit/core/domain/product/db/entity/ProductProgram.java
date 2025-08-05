package app.orbit.core.domain.product.db.entity;

import app.orbit.core.global.db.rds.meta.DomainEntityValue;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

/**
 * 상품 프로그램 클래스
 */
@Getter
@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ProductProgram implements DomainEntityValue {

    /**
     * 상품 프로그램 이름
     */
    private String name;

    /**
     * 상품 프로그램 시간
     */
    private Integer time;

    /**
     * 상품 프로그램 기간
     */
    @Embedded
    private ProductProgramPeriod period;

    /**
     * 상품 프로그램을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public ProductProgram(String name, Integer time, ProductProgramPeriod period) {
        this.name = name;
        this.time = time;
        this.period = period;
    }

    /**
     * 상품 프로그램을 생성한다.
     */
    public static ProductProgram create(String name, Integer time, LocalDate periodStartDate, LocalDate periodStopDate) {
        ProductProgramPeriod productProgramPeriod = ProductProgramPeriod.create(periodStartDate, periodStopDate);

        return ProductProgram.builder()
                .name(name)
                .time(time)
                .period(productProgramPeriod)
                .build();
    }

    /**
     * 상품 프로그램 생성 여부를 확인한다.
     */
    public Boolean isEntityCreated() {
        return this.name != null && this.time != null && this.period != null;
    }
}