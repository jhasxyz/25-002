package app.orbit.api.user.partner.domain.product.payload.request;

import app.orbit.core.domain.product.db.factory.payload.ProductPlaceChangeDto;
import app.orbit.core.domain.product.db.factory.payload.ProductProgramChangeDto;
import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 상품 프로그램 수정 요청
 * @param name 상품 프로그램 이름
 * @param placeName 상품 장소 이름
 * @param placeAddress 상품 장소 주소
 * @param placeLatitude 상품 장소 위도 (x)
 * @param placeLongitude 상품 장소 경도 (y)
 * @param time 상품 프로그램 시간
 * @param periodStartDate 상품 프로그램 기간 시작 시점
 * @param periodStopDate 상품 프로그램 기간 마감 시점
 */
public record ProductProgramChangeRequestDto(
    String name,
    String placeName,
    String placeAddress,
    Double placeLatitude,
    Double placeLongitude,
    Integer time,
    LocalDate periodStartDate,
    LocalDate periodStopDate
) implements ServerRequestPayload, Serializable {

    public ProductPlaceChangeDto toProductPlaceChangeDto() {
        return new ProductPlaceChangeDto(this.placeName, this.placeAddress, this.placeLatitude, this.placeLongitude);
    }

    public ProductProgramChangeDto toProductProgramChangeDto() {
        return new ProductProgramChangeDto(this.name, this.time, this.periodStartDate, this.periodStopDate);
    }
}