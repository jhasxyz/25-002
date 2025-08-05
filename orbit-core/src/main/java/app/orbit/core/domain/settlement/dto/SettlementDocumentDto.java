package app.orbit.core.domain.settlement.dto;

import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.settlement.db.entity.SettlementGroup;
import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 정산 문서
 * @param partner 파트너
 * @param productGroup 상품 그룹
 * @param settlementGroup 정산 그룹
 * @param settleDate 정산 시점
 * @param settlePayOutDate 정산 지급 시점
 */
public record SettlementDocumentDto(
    PartnerDto partner,
    ProductGroupDto productGroup,
    SettlementGroupDto settlementGroup,
    LocalDate settleDate,
    LocalDate settlePayOutDate
) implements ServerPayload, Serializable {

    /**
     * 정산 문서를 생성한다.
     */
    public static SettlementDocumentDto create(SettlementGroup settlementGroup, LocalDate settleDate, LocalDate settlePayOutDate) {
        return new SettlementDocumentDto(
                PartnerDto.create(settlementGroup.getProductGroup().getPartner()),
                ProductGroupDto.create(settlementGroup.getProductGroup()),
                SettlementGroupDto.create(settlementGroup),
                settleDate,
                settlePayOutDate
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
     * @param programName 상품 그룹 프로그램 이름
     */
    public record ProductGroupDto(
        String programName
    ) implements ServerPayload, Serializable {

        /**
         * 상품 그룹을 생성한다.
         */
        public static ProductGroupDto create(ProductGroup productGroup) {
            return new ProductGroupDto(
                    productGroup.getProductProgram().getName()
            );
        }
    }

    /**
     * 정산 그룹
     * @param totalAmount 총 정산 금액
     * @param totalSalesAmount 총 매출 금액
     * @param totalPaymentAmount 총 결제 금액
     * @param totalPaymentDiscountAmount 총 결제 할인 금액
     * @param chargeAmount 수수료 금액
     * @param paymentGatewayChargeAmount 결제 대행 수수료 금액
     * @param paymentGatewayChargeVatAmount 결제 대행 수수료 부가세 금액
     */
    public record SettlementGroupDto(
        Integer totalAmount,
        Integer totalSalesAmount,
        Integer totalPaymentAmount,
        Integer totalPaymentDiscountAmount,
        Integer chargeAmount,
        Integer paymentGatewayChargeAmount,
        Integer paymentGatewayChargeVatAmount
    ) implements ServerPayload, Serializable {

        public static SettlementGroupDto create(SettlementGroup settlementGroup) {
            return new SettlementGroupDto(
                    settlementGroup.getTotalAmount().intValue(),
                    settlementGroup.getTotalSalesAmount().intValue(),
                    settlementGroup.getTotalPaymentAmount().intValue(),
                    settlementGroup.getTotalPaymentDiscountAmount().intValue(),
                    settlementGroup.getChargeAmount().intValue(),
                    settlementGroup.getPaymentGatewayChargeAmount().intValue(),
                    settlementGroup.getPaymentGatewayChargeVatAmount().intValue()
            );
        }
    }
}