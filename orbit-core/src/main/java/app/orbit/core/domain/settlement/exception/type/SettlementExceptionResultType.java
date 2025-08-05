package app.orbit.core.domain.settlement.exception.type;

import app.orbit.core.global.exception.ServerExceptionResultType;
import app.orbit.core.global.exception.meta.ServerExceptionDocsDescription;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 정산 관련 예외 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum SettlementExceptionResultType implements ServerExceptionResultType {

    @ServerExceptionDocsDescription(value = "")
    SETTLEMENT_CHARGE_TYPE_NOT_EXISTED("", "정산 수수료 유형을 찾을 수 없습니다.", 404),

    @ServerExceptionDocsDescription(value = "")
    SETTLEMENT_GROUP_NOT_EXISTED("", "정산 그룹을 찾을 수 없습니다.", 404);

    private final String code;
    private final String message;
    private final Integer status;

    @Override
    public String getDescription() throws NoSuchFieldException {
        return "";
    }
}