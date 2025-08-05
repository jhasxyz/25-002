package app.orbit.api.user.domain.order.payload.response;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.entity.type.OrderStateType;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.product.db.entity.type.ProductGroupStateType;
import app.orbit.core.domain.product.db.entity.type.ProductGroupType;
import app.orbit.core.domain.ticket.db.entity.Ticket;
import app.orbit.core.domain.ticket.db.entity.type.TicketStageType;
import app.orbit.core.domain.ticket.service.helper.TicketUtils;
import app.orbit.core.global.db.rds.model.Picture;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * 주문 목록 조회 응답
 * @param id 주문 ID
 * @param code 주문 코드
 * @param name 주문 이름
 * @param number 주문 번호
 * @param quantity 주문 상품 수량
 * @param productGroup 상품 그룹
 * @param ticketStageType 티켓 유형
 * @param stateType 주문 상태 유형
 */
public record OrderListGetResponseDto(
    Long id,
    String code,
    String name,
    String number,
    Integer quantity,
    ProductGroupDto productGroup,
    TicketStageType ticketStageType,
    OrderStateType stateType
) implements ServerResponsePayload, Serializable {

    /**
     * 주문 목록 조회 응답을 생성한다.
     */
    public static OrderListGetResponseDto create(Order order, List<Ticket> tickets) {
        return new OrderListGetResponseDto(
                order.getId(),
                order.getCode(),
                order.getName(),
                order.getNumber(),
                order.getProductQuantitySum(),
                ProductGroupDto.create(order.getProductGroup()),
                TicketUtils.getTicketsStageType(order.getProductGroup(), tickets),
                order.getStateType()
        );
    }

    /**
     * 상품 그룹
     * @param id 상품 그룹 ID
     * @param placeName 상품 그룹 장소 이름
     * @param programName 상품 그룹 프로그램 이름
     * @param programPosterImage 상품 그룹 프로그램 포스터 이미지
     * @param programTime 상품 프로그램 시간
     * @param programPeriodStartDate 상품 그룹 프로그램 기간 시작 시점
     * @param programPeriodStopDate 상품 그룹 프로그램 기간 종료 시점
     * @param type 상품 그룹 유형
     * @param stateType 상품 그룹 상태 유형
     */
    public record ProductGroupDto(
        Long id,
        String placeName,
        String programName,
        String programPosterImage,
        Integer programTime,
        LocalDate programPeriodStartDate,
        LocalDate programPeriodStopDate,
        ProductGroupType type,
        ProductGroupStateType stateType
    ) implements ServerResponsePayload, Serializable {

        /**
         * 상품 그룹을 생성한다.
         */
        public static ProductGroupDto create(ProductGroup productGroup) {
            return new ProductGroupDto(
                    productGroup.getId(),
                    productGroup.getProductPlace().getName(),
                    productGroup.getProductProgram().getName(),
                    Picture.getImage(productGroup.getProductProgramDetail().getPoster()),
                    productGroup.getProductProgram().getTime(),
                    productGroup.getProductProgram().getPeriod().getStartDate(),
                    productGroup.getProductProgram().getPeriod().getStopDate(),
                    productGroup.getType(),
                    productGroup.getStateType()
            );
        }
    }
}