package app.orbit.api.user.partner.domain.ticket.payload.response;

import app.orbit.core.domain.ticket.db.entity.Ticket;
import app.orbit.core.domain.ticket.db.entity.TicketOption;
import app.orbit.core.domain.ticket.db.entity.type.TicketStateType;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.global.db.rds.model.Picture;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import org.springframework.data.domain.Page;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 티켓 목록 조회 응답
 * @param id 티켓 ID
 * @param code 티켓 코드
 * @param name 티켓 이름
 * @param number 티켓 번호
 * @param price 티켓 가격
 * @param optionPrice 티켓 옵션 가격
 * @param stateType 티켓 상태 유형
 * @param useDateTime 티켓 사용 시점
 * @param useCancelDateTime 티켓 사용 취소 시점
 * @param createDateTime 티켓 생성 시점
 * @param user 회원
 * @param ticketOptions 티켓 옵션 목록
 */
public record TicketListGetResponseDto(
    Long id,
    String code,
    String name,
    String number,
    Integer price,
    Integer optionPrice,
    TicketStateType stateType,
    LocalDateTime useDateTime,
    LocalDateTime useCancelDateTime,
    LocalDateTime createDateTime,
    UserDto user,
    List<TicketOptionDto> ticketOptions
) implements ServerResponsePayload, Serializable {

    /**
     * 티켓 목록 조회 응답을 생성한다.
     */
    public static TicketListGetResponseDto create(Ticket ticket) {
        return new TicketListGetResponseDto(
                ticket.getId(),
                ticket.getCode(),
                ticket.getName(),
                ticket.getNumber(),
                ticket.getPrice().intValue(),
                ticket.getOptionPriceSum().intValue(),
                ticket.getStateType(),
                ticket.getUseDateTime(),
                ticket.getUseCancelDateTime(),
                ticket.getCreateDateTime(),
                UserDto.create(ticket.getOrder().getUser()),
                TicketOptionDto.createAll(ticket.getTicketOptions())
        );
    }

    /**
     * 티켓 목록 조회 응답 목록을 생성한다.
     */
    public static Page<TicketListGetResponseDto> createAll(Page<Ticket> tickets) {
        return tickets.map(TicketListGetResponseDto::create);
    }

    /**
     * 회원
     * @param id 회원 ID
     * @param profileName 회원 프로필 이름
     * @param profileEmail 회원 프로필 이메일
     * @param profilePhoneNumber 회원 프로필 전화 번호
     * @param profilePictureImage 회원 프로필 사진 이미지
     */
    public record UserDto(
        Long id,
        String profileName,
        String profileEmail,
        String profilePhoneNumber,
        String profilePictureImage
    ) implements ServerResponsePayload, Serializable {

        /**
         * 회원을 생성한다.
         */
        public static UserDto create(User user) {
            return new UserDto(
                    user.getId(),
                    user.getProfile().getName(),
                    user.getProfile().getEmail(),
                    user.getProfile().getPhone().getNumber(),
                    Picture.getImage(user.getProfile().getPicture())
            );
        }
    }

    /**
     * 티켓 옵션
     * @param id 티켓 옵션 ID
     * @param choice 티켓 옵션 선택
     * @param choicePrice 티켓 옵션 선택 가격
     */
    public record TicketOptionDto(
        Long id,
        String choice,
        Integer choicePrice
    ) implements ServerResponsePayload, Serializable {

        /**
         * 티켓 옵션을 생성한다.
         */
        public static TicketOptionDto create(TicketOption ticketOption) {
            return new TicketOptionDto(
                    ticketOption.getId(),
                    ticketOption.getChoice(),
                    ticketOption.getChoicePrice().intValue()
            );
        }

        /**
         * 티켓 옵션 목록을 생성한다.
         */
        public static List<TicketOptionDto> createAll(List<TicketOption> ticketOptions) {
            return ticketOptions.stream().map(TicketOptionDto::create).toList();
        }
    }
}