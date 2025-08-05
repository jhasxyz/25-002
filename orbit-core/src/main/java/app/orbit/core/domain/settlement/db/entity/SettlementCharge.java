package app.orbit.core.domain.settlement.db.entity;

import app.orbit.core.global.db.rds.entity.AbstractEntity;
import app.orbit.core.global.db.rds.meta.DomainEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 정산 수수료 클래스
 */
@Getter
@Entity
@Table(
    name = "settlement_charge",
    indexes = {
        // @Index(name = "settlement_charge_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        // @UniqueConstraint(name = "settlement_charge_uk_1", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class SettlementCharge extends AbstractEntity implements DomainEntity {

    /**
     * 정산 수수료 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 정산 수수료 상세
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "name", column = @Column(name = "name", nullable = false)),
        @AttributeOverride(name = "charge.amount", column = @Column(name = "charge_amount", nullable = false)),
    })
    private SettlementChargeDetail settlementChargeDetail;

    /**
     * 정산
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private Settlement settlement;

    /**
     * 정산 수수료를 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public SettlementCharge(Settlement settlement, SettlementChargeDetail settlementChargeDetail) {
        this.settlement = settlement;
        this.settlementChargeDetail = settlementChargeDetail;
    }

    /**
     * 정산 수수료를 생성한다.
     */
    public static SettlementCharge create(Settlement settlement, SettlementChargeDetail settlementChargeDetail) {
        return SettlementCharge.builder()
                .settlement(settlement)
                .settlementChargeDetail(settlementChargeDetail)
                .build();
    }
}