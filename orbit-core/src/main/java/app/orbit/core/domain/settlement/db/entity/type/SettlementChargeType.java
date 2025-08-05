package app.orbit.core.domain.settlement.db.entity.type;

import app.orbit.core.domain.settlement.exception.SettlementException;
import app.orbit.core.domain.settlement.exception.type.SettlementExceptionResultType;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import java.util.Arrays;

/**
 * 정산 수수료 유형 클래스
 * - 파트너 등급(Basic, Pro, Premium) 미반영
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum SettlementChargeType {

    /**
     * PG 결제 사용 [플랫폼 이용 3.0% + 토스페이 카드/간편 결제 대행 3.4%]
     */
    WITH_PG("WITH_PG", "", 6.4),

    /**
     * PG 결제 미사용 [플랫폼 이용 3.0%]
     */
    WITHOUT_PG("WITHOUT_PG", "", 3.0);

    private final String code;
    private final String content;
    private final Double chargeRate;

    public Boolean isWithPG() {
        return this == WITH_PG;
    }

    public Boolean isWithoutPG() {
        return this == WITHOUT_PG;
    }

    public Boolean is(SettlementChargeType type) {
        return this == type;
    }

    public static SettlementChargeType getByCode(String code) {
        return Arrays.stream(SettlementChargeType.values())
                .filter(type -> type.getCode().equals(code))
                .findFirst()
                .orElseThrow(() -> new SettlementException(SettlementExceptionResultType.SETTLEMENT_CHARGE_TYPE_NOT_EXISTED));
    }
}