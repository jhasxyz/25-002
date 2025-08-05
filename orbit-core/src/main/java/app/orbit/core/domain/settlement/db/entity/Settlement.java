package app.orbit.core.domain.settlement.db.entity;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.global.db.rds.entity.AbstractEntity;
import app.orbit.core.global.db.rds.meta.DomainEntity;
import app.orbit.core.global.db.rds.model.Money;
import app.orbit.core.global.infrastructure.payment.payload.response.OuterPaymentSettlementResponseDto;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 정산 클래스
 */
@Getter
@Entity
@Table(
    name = "settlement",
    indexes = {
        // @Index(name = "settlement_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        // @UniqueConstraint(name = "settlement_uk_1", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Settlement extends AbstractEntity implements DomainEntity {

    /**
     * 정산 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 주문 코드
     */
    @Column(nullable = false)
    private String orderCode;

    /**
     * 결제 키
     */
    @Column(nullable = false)
    private String paymentKey;

    /**
     * 결제 수단
     */
    @Column(nullable = false)
    private String paymentMethod;

    /**
     * 정산 금액
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "amount", nullable = false)),
    })
    private Money amount;

    /**
     * 결제 금액
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "payment_amount", nullable = false)),
    })
    private Money paymentAmount;

    /**
     * 결제 수수료 금액
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "payment_charge_amount", nullable = false)),
    })
    private Money paymentChargeAmount;

    /**
     * 결제 수수료 부가세 금액
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "payment_charge_vat_amount", nullable = false)),
    })
    private Money paymentChargeVatAmount;

    /**
     * 결제 할부 수수료 금액
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "payment_installment_charge_amount", nullable = true)),
    })
    private Money paymentInstallmentChargeAmount;

    /**
     * 정산 시점 [정산 매출 시점]
     */
    @Column(nullable = true)
    private LocalDate settleDate;

    /**
     * 정산 지급 시점 [정산 지급 시점 또는 정산 지급 예정 시점]
     */
    @Column(nullable = true)
    private LocalDate settlePayOutDate;

    /**
     * 거래 승인 시점
     */
    @Column(nullable = true)
    private LocalDateTime transactionCompleteDateTime;

    /**
     * 상품 그룹
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private ProductGroup productGroup;

    /**
     * 정산 수수료 상세 목록
     */
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "settlement")
    private final List<SettlementCharge> settlementCharges = new ArrayList<>();

    /**
     * 정산을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public Settlement(ProductGroup productGroup, String orderCode, String paymentKey, String paymentMethod, Money amount, Money paymentAmount, Money paymentChargeAmount, Money paymentChargeVatAmount, Money paymentInstallmentChargeAmount, LocalDate settleDate, LocalDate settlePayOutDate, LocalDateTime transactionCompleteDateTime) {
        this.productGroup = productGroup;
        this.orderCode = orderCode;
        this.paymentKey = paymentKey;
        this.paymentMethod = paymentMethod;
        this.amount = amount;
        this.paymentAmount = paymentAmount;
        this.paymentChargeAmount = paymentChargeAmount;
        this.paymentChargeVatAmount = paymentChargeVatAmount;
        this.paymentInstallmentChargeAmount = paymentInstallmentChargeAmount;
        this.settleDate = settleDate;
        this.settlePayOutDate = settlePayOutDate;
        this.transactionCompleteDateTime = transactionCompleteDateTime;
    }

    /**
     * 정산을 생성한다.
     * - 테스트 결제에서 정산 내역을 조회할 수 없기 때문에 주문 데이터로 가정한다.
     */
    public static Settlement create(Order order) {
        double paymentGatewayChargeRate = 0.034; // 카드/간편결제 기준 3.4%
        Money paymentAmount = order.getPayment().getAmount(); // 결제 금액
        Money paymentGatewayChargeAmount = paymentAmount.multiply(paymentGatewayChargeRate).round(); // PG 수수료 금액 (수수료 공급가액 + 수수료 부가세)
        Money paymentGatewayChargeSupplyAmount = paymentGatewayChargeAmount.divide(1.1, RoundingMode.DOWN); // PG 수수료 공급가액
        Money paymentGatewayChargeVatAmount = paymentGatewayChargeAmount.minus(paymentGatewayChargeSupplyAmount); // PG 수수료 부가세
        Money amount = paymentAmount.minus(paymentGatewayChargeAmount); // 최종 정산 금액

        return Settlement.builder()
                .productGroup(order.getProductGroup())
                .orderCode(order.getCode())
                .paymentKey(order.getPaymentGateway().getKey())
                .paymentMethod(order.getPaymentGateway().getMethod())
                .amount(amount)
                .paymentAmount(paymentAmount)
                .paymentChargeAmount(paymentGatewayChargeSupplyAmount)
                .paymentChargeVatAmount(paymentGatewayChargeVatAmount)
                .paymentInstallmentChargeAmount(null) // 카드 결제 할부 수수료는 고려하지 않음
                .settleDate(null) // 정산 기준 시점은 고려하지 않음
                .settlePayOutDate(null) // 정산 지급 기준 시점은 고려하지 않음
                .transactionCompleteDateTime(order.getPayDateTime())
                .build();
    }

    /**
     * 정산을 생성한다.
     */
    public static Settlement create(ProductGroup productGroup, OuterPaymentSettlementResponseDto outerSettlementDto) {
        Settlement settlement = Settlement.builder()
                .productGroup(productGroup)
                .orderCode(outerSettlementDto.orderId())
                .paymentKey(outerSettlementDto.paymentKey())
                .paymentMethod(outerSettlementDto.method())
                .amount(Money.create(outerSettlementDto.payOutAmount()))
                .paymentAmount(Money.create(outerSettlementDto.amount()))
                .paymentChargeAmount(Money.create(outerSettlementDto.supplyAmount()))
                .paymentChargeVatAmount(Money.create(outerSettlementDto.vat()))
                .paymentInstallmentChargeAmount(Money.create(outerSettlementDto.interestFee()))
                .settleDate(outerSettlementDto.soldDate())
                .settlePayOutDate(outerSettlementDto.paidOutDate())
                .transactionCompleteDateTime(outerSettlementDto.approvedAt())
                .build();

        List<SettlementChargeDetail> settlementChargeDetails = outerSettlementDto.fees().stream().map(SettlementChargeDetail::create).toList();
        List<SettlementCharge> settlementCharges = settlementChargeDetails.stream().map(settlementChargeDetail -> SettlementCharge.create(settlement, settlementChargeDetail)).toList();

        settlement.settlementCharges.addAll(settlementCharges);

        return settlement;
    }
}