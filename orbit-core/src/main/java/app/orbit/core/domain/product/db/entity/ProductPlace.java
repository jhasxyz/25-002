package app.orbit.core.domain.product.db.entity;

import app.orbit.core.global.db.rds.meta.DomainEntityValue;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 상품 장소 클래스
 */
@Getter
@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ProductPlace implements DomainEntityValue {

    /**
     * 상품 장소 이름
     */
    private String name;

    /**
     * 상품 장소 주소
     */
    private String address;

    /**
     * 상품 장소 위도 (x)
     */
    private Double latitude;

    /**
     * 상품 장소 경도 (y)
     */
    private Double longitude;

    /**
     * 상품 장소를 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public ProductPlace(String name, String address, Double latitude, Double longitude) {
        this.name = name;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    /**
     * 상품 장소를 생성한다.
     */
    public static ProductPlace create(String name, String address, Double latitude, Double longitude) {
        return ProductPlace.builder()
                .name(name)
                .address(address)
                .latitude(latitude)
                .longitude(longitude)
                .build();
    }

    /**
     * 상품 장소 생성 여부를 확인한다.
     */
    public Boolean isEntityCreated() {
        return this.name != null && this.address != null && this.latitude != null && this.longitude != null;
    }
}