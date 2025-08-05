package app.orbit.api.user.domain.ticket.payload.response;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.product.db.entity.type.ProductGroupStateType;
import app.orbit.core.domain.product.db.entity.type.ProductGroupType;
import app.orbit.core.domain.ticket.db.entity.Ticket;
import app.orbit.core.global.db.rds.model.Picture;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 티켓 목록 조회 응답
 * @param orderCode 주문 코드
 * @param orderNumber 주문 번호
 * @param productGroup 상품 그룹
 * @param tickets 티켓 목록
 */
public record TicketListGetResponseDto(
    String orderCode,
    String orderNumber,
    ProductGroupDto productGroup,
    List<TicketDto> tickets
) implements ServerResponsePayload, Serializable {

    /**
     * 티켓 목록 조회 응답을 생성한다.
     */
    public static TicketListGetResponseDto create(Order order, List<Ticket> tickets) {
        return new TicketListGetResponseDto(
                order.getCode(),
                order.getNumber(),
                ProductGroupDto.create(order.getOrderProduct().getProduct().getProductGroup()),
                TicketDto.createAll(tickets)
        );
    }

    /**
     * 상품 그룹
     * @param id 상품 그룹 ID
     * @param placeName 상품 장소 이름
     * @param programName 상품 프로그램 이름
     * @param programDetailPosterImage 상품 프로그램 상세 포스터 이미지
     * @param programTime 상품 프로그램 시간
     * @param programPeriodStartDate 상품 프로그램 기간 시작 시점
     * @param programPeriodStopDate 상품 프로그램 기간 마감 시점
     * @param type 상품 그룹 유형
     * @param stateType 상품 그룹 상태 유형
     */
    public record ProductGroupDto(
        Long id,
        String placeName,
        String programName,
        String programDetailPosterImage,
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

    /**
     * 티켓
     * @param id 티켓 ID
     * @param code 티켓 코드
     * @param name 티켓 이름
     * @param number 티켓 번호
     * @param price 티켓 가격
     * @param optionPrice 티켓 옵션 가격
     * @param useDateTime 티켓 사용 시점
     * @param useCancelDateTime 티켓 사용 취소 시점
     * @param createDateTime 티켓 생성 시점
     */
    public record TicketDto(
        Long id,
        String code,
        String name,
        String number,
        Integer price,
        Integer optionPrice,
        LocalDateTime useDateTime,
        LocalDateTime useCancelDateTime,
        LocalDateTime createDateTime
    ) implements ServerResponsePayload, Serializable {

        /**
         * 티켓을 생성한다.
         */
        public static TicketDto create(Ticket ticket) {
            return new TicketDto(
                    ticket.getId(),
                    ticket.getCode(),
                    ticket.getName(),
                    ticket.getNumber(),
                    ticket.getPrice().intValue(),
                    ticket.getOptionPriceSum().intValue(),
                    ticket.getUseDateTime(),
                    ticket.getUseCancelDateTime(),
                    ticket.getCreateDateTime()
            );
        }

        /**
         * 티켓 목록을 생성한다.
         */
        public static List<TicketDto> createAll(List<Ticket> tickets) {
            return tickets.stream().map(TicketDto::create).toList();
        }
    }
}