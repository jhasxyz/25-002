package app.orbit.core.domain.product.db.factory.payload;

import app.orbit.core.domain.product.db.entity.type.ProductGroupType;
import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 상품 그룹 생성 클래스
 * @param programName 상품 프로그램 이름
 * @param programTime 상품 프로그램 시간
 * @param programPeriodStartDate 상품 프로그램 기간 시작 시점
 * @param programPeriodStopDate 상품 프로그램 기간 마감 시점
 * @param type 상품 그룹 유형
 */
public record ProductGroupCreateDto(
    String programName,
    Integer programTime,
    LocalDate programPeriodStartDate,
    LocalDate programPeriodStopDate,
    ProductGroupType type
) implements ServerPayload, Serializable {
    // ...
}