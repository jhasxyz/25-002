package app.orbit.api.user.domain.product.payload.response;

import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.product.db.entity.type.ProductGroupStateType;
import app.orbit.core.domain.product.db.entity.type.ProductGroupType;
import app.orbit.core.global.db.rds.model.Picture;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * 상품 그룹 조회 응답
 * @param id 상품 그룹 ID
 * @param partner 파트너
 * @param productPlace 상품 장소
 * @param productProgram 상품 프로그램
 * @param productProgramDetail 상품 프로그램 상세
 * @param type 상품 그룹 유형
 * @param stateType 상품 그룹 상태 유형
 */
public record ProductGroupListGetResponseDto(
    Long id,
    PartnerDto partner,
    ProductPlaceDto productPlace,
    ProductProgramDto productProgram,
    ProductProgramDetailDto productProgramDetail,
    ProductGroupType type,
    ProductGroupStateType stateType
) implements ServerResponsePayload, Serializable {

    /**
     * 상품 그룹 조회 응답을 생성한다.
     */
    public static ProductGroupListGetResponseDto create(ProductGroup productGroup) {
        return new ProductGroupListGetResponseDto(
                productGroup.getId(),
                PartnerDto.create(productGroup.getPartner()),
                ProductPlaceDto.create(productGroup),
                ProductProgramDto.create(productGroup),
                ProductProgramDetailDto.create(productGroup),
                productGroup.getType(),
                productGroup.getStateType()
        );
    }

    /**
     * 상품 그룹 조회 응답 목록을 생성한다.
     */
    public static List<ProductGroupListGetResponseDto> createAll(List<ProductGroup> productGroups) {
        return productGroups.stream().map(ProductGroupListGetResponseDto::create).toList();
    }

    /**
     * 파트너
     * @param id 파트너 ID
     * @param profileName 파트너 프로필 이름
     * @param profileEmail 파트너 프로필 이메일
     * @param profilePhoneNumber 파트너 프로필 연락처 번호
     * @param profilePictureImage 파트너 프로필 사진 이미지
     */
    public record PartnerDto(
        Long id,
        String profileName,
        String profileEmail,
        String profilePhoneNumber,
        String profilePictureImage
    ) implements Serializable {

        /**
         * 파트너를 생성한다.
         */
        public static PartnerDto create(Partner partner) {
            return new PartnerDto(
                    partner.getId(),
                    partner.getProfile().getName(),
                    partner.getProfile().getEmail(),
                    partner.getProfile().getPhone().getNumber(),
                    Picture.getImage(partner.getProfile().getPicture())
            );
        }
    }

    /**
     * 상품 장소
     * @param name 상품 장소 이름
     * @param address 상품 장소 주소
     * @param latitude 상품 장소 위도 (x)
     * @param longitude 상품 장소 경도 (y)
     */
    public record ProductPlaceDto(
        String name,
        String address,
        Double latitude,
        Double longitude
    ) implements ServerResponsePayload, Serializable {

        /**
         * 상품 장소를 생성한다.
         */
        public static ProductPlaceDto create(ProductGroup productGroup) {
            return new ProductPlaceDto(
                    productGroup.getProductPlace().getName(),
                    productGroup.getProductPlace().getAddress(),
                    productGroup.getProductPlace().getLatitude(),
                    productGroup.getProductPlace().getLongitude()
            );
        }
    }

    /**
     * 상품 프로그램
     * @param name 상품 프로그램 이름
     * @param time 상품 프로그램 시간
     * @param periodStartDate 상품 프로그램 기간 시작 시점
     * @param periodStopDate 상품 프로그램 기간 종료 시점
     */
    public record ProductProgramDto(
        String name,
        Integer time,
        LocalDate periodStartDate,
        LocalDate periodStopDate
    ) implements ServerResponsePayload, Serializable {

        /**
         * 상품 프로그램을 생성한다.
         */
        public static ProductProgramDto create(ProductGroup productGroup) {
            return new ProductProgramDto(
                    productGroup.getProductProgram().getName(),
                    productGroup.getProductProgram().getTime(),
                    productGroup.getProductProgram().getPeriod().getStartDate(),
                    productGroup.getProductProgram().getPeriod().getStopDate()
            );
        }
    }

    /**
     * 상품 프로그램 상세
     * @param post 상품 프로그램 상세 내용
     * @param posterImage 상품 프로그램 상세 포스터
     */
    public record ProductProgramDetailDto(
        String post,
        String posterImage
    ) implements ServerResponsePayload, Serializable {

        /**
         * 상품 프로그램 상세를 생성한다.
         */
        public static ProductProgramDetailDto create(ProductGroup productGroup) {
            return new ProductProgramDetailDto(
                    productGroup.getProductProgramDetail().getPost(),
                    Picture.getImage(productGroup.getProductProgramDetail().getPoster())
            );
        }
    }
}