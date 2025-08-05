package app.orbit.api.user.partner.domain.product.payload.request;

import app.orbit.core.domain.product.db.entity.type.ProductGroupType;
import app.orbit.core.domain.product.db.factory.payload.ProductGroupCreateDto;
import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 상품 그룹 생성 요청
 * @param partnerId 파트너 ID
 * @param programName 상품 프로그램 이름
 * @param programTime 상품 프로그램 시간
 * @param programPeriodStartDate 상품 프로그램 기간 시작 시점
 * @param programPeriodStopDate 상품 프로그램 기간 마감 시점
 * @param type 상품 그룹 유형
 */
public record ProductGroupCreateRequestDto(
    Long partnerId,
    String programName,
    Integer programTime,
    LocalDate programPeriodStartDate,
    LocalDate programPeriodStopDate,
    ProductGroupType type
) implements ServerRequestPayload, Serializable {

    public ProductGroupCreateDto toProductGroupCreateDto() {
        return new ProductGroupCreateDto(this.programName, this.programTime, this.programPeriodStartDate, this.programPeriodStopDate, this.type);
    }
}