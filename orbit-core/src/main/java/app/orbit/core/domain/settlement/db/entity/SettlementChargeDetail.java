package app.orbit.core.domain.settlement.db.entity;

import app.orbit.core.global.db.rds.meta.DomainEntityValue;
import app.orbit.core.global.db.rds.model.Money;
import app.orbit.core.global.infrastructure.payment.payload.response.OuterPaymentSettlementFeeDto;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 정산 수수료 상세 클래스
 */
@Getter
@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class SettlementChargeDetail implements DomainEntityValue {

    /**
     * 정산 수수료 이름
     */
    private String name;

    /**
     * 정산 수수료
     */
    private Money charge;

    /**
     * 정산 수수료 상세를 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public SettlementChargeDetail(String name, Money charge) {
        this.name = name;
        this.charge = charge;
    }

    /**
     * 정산 수수료 상세를 생성한다.
     */
    public static SettlementChargeDetail create(OuterPaymentSettlementFeeDto outerPaymentSettlementFeeDto) {
        return SettlementChargeDetail.builder()
                .name(outerPaymentSettlementFeeDto.type())
                .charge(Money.create(outerPaymentSettlementFeeDto.fee()))
                .build();
    }
}