package app.orbit.core.domain.ticket.service.helper;

import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.ticket.db.entity.Ticket;
import app.orbit.core.domain.ticket.db.entity.type.TicketStageType;
import app.orbit.core.domain.ticket.db.entity.type.TicketStateType;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import java.util.List;
import java.util.UUID;

/**
 * 티켓 관련 유틸리티 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class TicketUtils {

    /**
     * 티켓 코드를 생성한다.
     */
    public static String createTicketCode() {
        return UUID.randomUUID().toString();
    }

    /**
     * 티켓 번호를 생성한다.
     * - ticketId: 1 -> 000001 (6자리)
     * - ticketId: 1000000 -> 1000000 (7자리)
     */
    public static String createTicketNumber(Long ticketId) {
        int length = Math.max(6, String.valueOf(ticketId).length());

        return String.format("T%0" + length + "d", ticketId);
    }

    /**
     * 티켓 수량을 가져온다.
     */
    public static Integer getTicketQuantity(List<Ticket> tickets) {
        return tickets.size();
    }

    /**
     * 티켓 번호 목록을 가져온다.
     */
    public static List<String> getTicketNumbers(List<Ticket> tickets) {
        return tickets.stream().map(Ticket::getNumber).toList();
    }

    /**
     * 티켓 번호 목록 이름을 가져온다.
     */
    public static String getTicketNumbersName(List<Ticket> tickets) {
        List<String> ticketNumbers = getTicketNumbers(tickets);

        if (ticketNumbers.isEmpty()) { // 티켓이 0장인 경우
            return "";
        } else if (ticketNumbers.size() == 1) { // 티켓이 1장인 경우
            return String.format("%s (%d매)", ticketNumbers.getFirst(), ticketNumbers.size());
        } else { // 티켓이 1장 초과인 경우
            return String.format("%s ~ %s (%d매)", ticketNumbers.getFirst(), ticketNumbers.getLast(), ticketNumbers.size());
        }
    }

    /**
     * 티켓 상태 유형을 가져온다.
     */
    public static TicketStageType getTicketsStageType(ProductGroup productGroup, List<Ticket> tickets) {
        // 티켓 수량이 0장인 경우
        if (getTicketQuantity(tickets) == 0) {
            return TicketStageType.PENDING_CHECKED;
        }

        List<TicketStateType> ticketStateTypes = getTicketStateTypes(tickets);

        // 티켓 사용 기한이 만료된 경우
        if (productGroup.isDisplayClosed()) {
            return TicketStageType.EXPIRED;
        }

        // 티켓이 사용된 경우
        if (isUsed(ticketStateTypes)) {
            return TicketStageType.USED;
        }

        // 예매가 완료된 경우
        if (isTicketOrderCompleted(ticketStateTypes)) {
            return TicketStageType.ORDER_COMPLETED;
        }

        // 예매가 취소된 경우
        if (isTicketOrderCanceled(ticketStateTypes)) {
            return TicketStageType.ORDER_CANCELED;
        }

        // 티켓이 사용 중인 경우 [일부 티켓이 사용된 경우]
        return TicketStageType.PENDING_USED;
    }

    /**
     * 티켓 상태 유형을 가져온다.
     */
    public static Boolean isUsed(List<TicketStateType> ticketStateTypes) {
        return ticketStateTypes.stream().allMatch(TicketStateType::isUsed);
    }

    /**
     * 티켓 상태 유형을 가져온다.
     */
    public static Boolean isTicketOrderCompleted(List<TicketStateType> ticketStateTypes) {
        return ticketStateTypes.stream().allMatch(TicketStateType::isOrderCompleted);
    }

    /**
     * 티켓 상태 유형을 가져온다.
     */
    public static Boolean isTicketOrderCanceled(List<TicketStateType> ticketStateTypes) {
        return ticketStateTypes.stream().anyMatch(TicketStateType::isOrderCanceled);
    }

    /**
     * 티켓 상태 유형 목록을 가져온다.
     */
    public static List<TicketStateType> getTicketStateTypes(List<Ticket> tickets) {
        return tickets.stream().map(Ticket::getStateType).toList();
    }
}