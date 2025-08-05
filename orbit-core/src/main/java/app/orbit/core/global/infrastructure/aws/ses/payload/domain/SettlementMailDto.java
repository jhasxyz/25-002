package app.orbit.core.global.infrastructure.aws.ses.payload.domain;

import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;

/**
 * 정산 메일
 * @param partner 파트너
 * @param productGroup 상품 그룹
 */
public record SettlementMailDto(
    PartnerDto partner,
    ProductGroupDto productGroup
) implements ServerPayload, Serializable {

    /**
     * 정산 메일을 생성한다.
     */
    public static SettlementMailDto create(ProductGroup productGroup) {
        return new SettlementMailDto(
                PartnerDto.create(productGroup.getPartner()),
                ProductGroupDto.create(productGroup)
        );
    }

    /**
     * 파트너
     * @param profileName 파트너 프로필 이름
     * @param profileEmail 파트너 프로필 이메일
     * @param profilePhoneNumber 파트너 프로필 전화 번호
     */
    public record PartnerDto(
        String profileName,
        String profileEmail,
        String profilePhoneNumber
    ) implements ServerPayload, Serializable {

        /**
         * 파트너를 생성한다.
         */
        public static PartnerDto create(Partner partner) {
            return new PartnerDto(
                    partner.getProfile().getName(),
                    partner.getProfile().getEmail(),
                    partner.getProfile().getPhone().getNumber()
            );
        }
    }

    /**
     * 상품 그룹
     * @param id 상품 그룹 ID
     * @param programName 상품 그룹 프로그램 이름
     */
    public record ProductGroupDto(
        Long id,
        String programName
    ) implements ServerPayload, Serializable {

        /**
         * 상품 그룹을 생성한다.
         */
        public static ProductGroupDto create(ProductGroup productGroup) {
            return new ProductGroupDto(
                    productGroup.getId(),
                    productGroup.getProductProgram().getName()
            );
        }
    }
}