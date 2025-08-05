package app.orbit.core.domain.settlement.db.entity;

import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.settlement.db.entity.type.SettlementGroupStateType;
import app.orbit.core.global.db.rds.entity.AbstractEntity;
import app.orbit.core.global.db.rds.meta.DomainEntity;
import app.orbit.core.global.db.rds.model.Money;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 정산 그룹 클래스
 */
@Getter
@Entity
@Table(
    name = "settlement_group",
    indexes = {
        // @Index(name = "settlement_group_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "settlement_group_uk_1", columnNames = {"product_group_id"}),
        // @UniqueConstraint(name = "settlement_group_uk_2", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class SettlementGroup extends AbstractEntity implements DomainEntity {

    /**
     * 정산 그룹 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 총 정산 금액
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "total_amount", nullable = false)),
    })
    private Money totalAmount;

    /**
     * 총 매출 금액
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "total_sales_amount", nullable = false)),
    })
    private Money totalSalesAmount;

    /**
     * 총 결제 금액
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "total_payment_amount", nullable = false)),
    })
    private Money totalPaymentAmount;

    /**
     * 총 결제 할인 금액
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "total_payment_discount_amount", nullable = false)),
    })
    private Money totalPaymentDiscountAmount;

    /**
     * 수수료 금액
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "charge_amount", nullable = false)),
    })
    private Money chargeAmount;

    /**
     * 결제 대행 수수료 금액
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "payment_gateway_charge_amount", nullable = false)),
    })
    private Money paymentGatewayChargeAmount;

    /**
     * 결제 대행 수수료 부가세 금액
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "payment_gateway_charge_vat_amount", nullable = false)),
    })
    private Money paymentGatewayChargeVatAmount;

    /**
     * 상품 그룹
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private ProductGroup productGroup;

    /**
     * 정산 상태 유형
     */
    @Enumerated(value = EnumType.STRING)
    private SettlementGroupStateType stateType;

    /**
     * 정산 그룹을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public SettlementGroup(ProductGroup productGroup, Money totalAmount, Money totalSalesAmount, Money totalPaymentAmount, Money totalPaymentDiscountAmount, Money chargeAmount, Money paymentGatewayChargeAmount, Money paymentGatewayChargeVatAmount, SettlementGroupStateType stateType) {
        this.productGroup = productGroup;
        this.totalAmount = totalAmount;
        this.totalSalesAmount = totalSalesAmount;
        this.totalPaymentAmount = totalPaymentAmount;
        this.totalPaymentDiscountAmount = totalPaymentDiscountAmount;
        this.chargeAmount = chargeAmount;
        this.paymentGatewayChargeAmount = paymentGatewayChargeAmount;
        this.paymentGatewayChargeVatAmount = paymentGatewayChargeVatAmount;
        this.stateType = stateType;
    }

    /**
     * 정산 그룹을 생성한다.
     */
    public static SettlementGroup create(ProductGroup productGroup, Money totalAmount, Money totalSalesAmount, Money totalPaymentAmount, Money totalPaymentDiscountAmount, Money chargeAmount, Money paymentGatewayChargeAmount, Money paymentGatewayChargeVatAmount) {
        return SettlementGroup.builder()
                .productGroup(productGroup)
                .totalAmount(totalAmount)
                .totalSalesAmount(totalSalesAmount)
                .totalPaymentAmount(totalPaymentAmount)
                .totalPaymentDiscountAmount(totalPaymentDiscountAmount)
                .chargeAmount(chargeAmount)
                .paymentGatewayChargeAmount(paymentGatewayChargeAmount)
                .paymentGatewayChargeVatAmount(paymentGatewayChargeVatAmount)
                .stateType(SettlementGroupStateType.READY)
                .build();
    }
}