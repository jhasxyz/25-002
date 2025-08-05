package app.orbit.core.domain.product.exception.type;

import app.orbit.core.global.exception.ServerExceptionResultType;
import app.orbit.core.global.exception.meta.ServerExceptionDocsDescription;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 상품 관련 예외 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum ProductExceptionResultType implements ServerExceptionResultType {

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_GROUP_NOT_CHANGEABLE_BY_DISPLAYED_STATE("", "이미 전시 중인 상품 그룹은 수정할 수 없습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_GROUP_NOT_ACCESSIBLE_BY_DISPLAY_PREPARING_STATE("", "전시 준비 중인 상품 그룹은 조회할 수 없습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_GROUP_ORDERABLE_DATE_ALREADY_PASSED("", "상품 그룹을 주문할 수 있는 시점을 초과하였습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_GROUP_NOT_CHANGE_DISPLAYED_STATE("", "상품 그룹을 전시 중 상태로 수정할 수 없습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_GROUP_ALREADY_DISPLAYED_STATE("", "이미 전시 중인 상품 그룹입니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_GROUP_ALREADY_SETTLING_STATE("", "이미 정산 중인 상품 그룹입니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_GROUP_ALREADY_DISPLAY_CLOSED_STATE("", "이미 전시 종료된 상품 그룹입니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_GROUP_ALREADY_DISPLAY_PREPARING_STATE("", "이미 전시 준비 중인 상품 그룹입니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_GROUP_ALREADY_DELETED_STATE("", "이미 삭제된 상품 그룹입니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_GROUP_NOT_DELETE_BY_TICKET_ISSUED("", "이미 티켓이 발급된 상품 그룹은 삭제할 수 없습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_GROUP_NOT_DELETE_BY_DISPLAYED_STATE("", "전시 중인 상품 그룹은 삭제할 수 없습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_PROGRAM_PERIOD_NOT_VALID("", "상품 프로그램 기간이 잘못되었습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_GROUP_STATE_NOT_CHANGEABLE("", "상품 그룹 상태를 수정할 수 없습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_PRICE_NOT_VALID("", "상품 가격이 잘못되었습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_ORDER_QUANTITY_NOT_VALID("", "상품 주문 수량이 잘못되었습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_NOT_IN_PRODUCT_GROUP("", "상품 그룹에 속한 상품이 아닙니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    OPTION_GROUP_ALREADY_APPLIED("", "이미 적용된 옵션 그룹입니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    OPTION_NAME_NOT_VALID("", "옵션 이름이 잘못되었습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_ORDER_QUANTITY_LIMIT_EXCEEDED("", "상품 주문 수량 제한을 초과하였습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    OPTION_GROUP_NOT_APPLICABLE("", "옵션 그룹을 적용할 수 없습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_NOT_DELETABLE("", "상품을 삭제할 수 없습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    OPTION_GROUP_NOT_DELETABLE("", "옵션 그룹을 삭제할 수 없습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    OPTION_PRICE_NOT_VALID("", "옵션 가격이 잘못되었습니다.", 400),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_GROUP_NOT_EXISTED("", "상품 그룹을 찾을 수 없습니다.", 404),

    @ServerExceptionDocsDescription(value = "")
    PRODUCT_NOT_EXISTED("", "상품을 찾을 수 없습니다.", 404),

    @ServerExceptionDocsDescription(value = "")
    OPTION_GROUP_NOT_EXISTED("", "옵션 그룹을 찾을 수 없습니다.", 404),

    @ServerExceptionDocsDescription(value = "")
    OPTION_NOT_EXISTED("", "옵션을 찾을 수 없습니다.", 404);

    private final String code;
    private final String message;
    private final Integer status;

    @Override
    public String getDescription() throws NoSuchFieldException {
        return "";
    }
}