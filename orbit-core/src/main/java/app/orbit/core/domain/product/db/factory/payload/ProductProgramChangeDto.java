package app.orbit.core.domain.product.db.factory.payload;

import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 상품 프로그램 수정
 * @param name 상품 프로그램 이름
 * @param time 상품 프로그램 시간
 * @param periodStartDate 상품 프로그램 기간 시작 시점
 * @param periodStopDate 상품 프로그램 기간 마감 시점
 */
public record ProductProgramChangeDto(
    String name,
    Integer time,
    LocalDate periodStartDate,
    LocalDate periodStopDate
) implements ServerPayload, Serializable {
    // ...
}