package app.orbit.core.domain.product.db.factory.payload;

import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;

/**
 * 상품 장소 수정
 * @param name 상품 장소 이름
 * @param address 상품 장소 주소
 * @param latitude 상품 장소 위도 (x)
 * @param longitude 상품 장소 경도 (y)
 */
public record ProductPlaceChangeDto(
    String name,
    String address,
    Double latitude,
    Double longitude
) implements ServerPayload, Serializable {
    // ...
}