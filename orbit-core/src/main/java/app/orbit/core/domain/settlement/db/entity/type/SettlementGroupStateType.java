package app.orbit.core.domain.settlement.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 정산 그룹 상태 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum SettlementGroupStateType {

    /**
     * 정산 준비
     */
    READY("READY", "정산 준비"),

    /**
     * 정산 산정
     */
    CALCULATED("CALCULATED", "정산 산정"),

    /**
     * 정산 완료
     */
    COMPLETED("COMPLETED", "정산 완료");

    private final String code;
    private final String content;

    public Boolean isReady() {
        return this == READY;
    }

    public Boolean isCalculated() {
        return this == CALCULATED;
    }

    public Boolean isCompleted() {
        return this == COMPLETED;
    }

    public Boolean is(SettlementGroupStateType type) {
        return this == type;
    }
}