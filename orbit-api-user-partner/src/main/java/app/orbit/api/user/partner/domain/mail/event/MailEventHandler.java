package app.orbit.api.user.partner.domain.mail.event;

import app.orbit.api.user.partner.domain.mail.service.MailService;
import app.orbit.core.domain.order.event.OrderCancelEvent;
import app.orbit.core.domain.order.event.OrderCompleteEvent;
import app.orbit.core.domain.partner.event.PartnerCreateEvent;
import app.orbit.core.domain.partner.event.PartnerUserCreateEvent;
import app.orbit.core.domain.user.event.UserCreateEvent;
import app.orbit.core.global.infrastructure.aws.ses.payload.MailType;
import app.orbit.core.global.infrastructure.aws.ses.payload.domain.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Slf4j
@Component
@RequiredArgsConstructor
public class MailEventHandler {
    private final MailService mailService;

    /**
     * 회원 가입 이벤트에 의한 메일 발송
     * - 외부 서비스를 사용하므로 비동기 처리한다.
     * - 기존 트랜잭션이 커밋된 후에 실행(AFTER_COMMIT)되므로 @TransactionalEventListener 어노테이션을 사용한다.
     */
    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, classes = {UserCreateEvent.class})
    public void handle(UserCreateEvent event) {
        log.info("[INFO] 회원 가입 이벤트 처리 [User ID: {}]", event.getUserId());

        UserCreateMailDto mailTypeDto = UserCreateMailDto.create(event.getUserName(), event.getUserProfileName(), event.getUserProfileEmail());

        mailService.send(MailType.USER_CREATE_MAIL, mailTypeDto);
    }

    /**
     * 파트너 가입 이벤트에 의한 메일 발송
     * - 외부 서비스를 사용하므로 비동기 처리한다.
     * - 기존 트랜잭션이 커밋된 후에 실행(AFTER_COMMIT)되므로 @TransactionalEventListener 어노테이션을 사용한다.
     */
    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, classes = {PartnerCreateEvent.class})
    public void handle(PartnerCreateEvent event) {
        log.info("[INFO] 파트너 가입 이벤트 처리 [Partner ID: {}]", event.getPartnerId());

        PartnerCreateMailDto mailTypeDto = PartnerCreateMailDto.create(event.getUserName(), event.getUserProfileName(), event.getUserProfileEmail(), event.getPartnerProfileName(), event.getPartnerProfileEmail());

        mailService.send(MailType.PARTNER_CREATE_MAIL, mailTypeDto);
    }

    /**
     * 파트너 회원 가입 초대 이벤트에 의한 메일 발송
     * - 외부 서비스를 사용하므로 비동기 처리한다.
     * - 기존 트랜잭션이 커밋된 후에 실행(AFTER_COMMIT)되므로 @TransactionalEventListener 어노테이션을 사용한다.
     */
    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, classes = {PartnerUserCreateEvent.class})
    public void handle(PartnerUserCreateEvent event) {
        log.info("[INFO] 파트너 회원 가입 이벤트 처리 [Partner User ID: {}]", event.getPartnerUserId());

        PartnerUserCreateMailDto mailTypeDto = PartnerUserCreateMailDto.create(event.getUserName(), event.getUserProfileName(), event.getUserProfileEmail(), event.getPartnerProfileName());

        mailService.send(MailType.PARTNER_USER_CREATE_MAIL, mailTypeDto);
    }

    /**
     * 주문 완료 이벤트에 의한 메일 발송
     * - 외부 서비스를 사용하므로 비동기 처리한다.
     * - 기존 트랜잭션이 커밋된 후에 실행(AFTER_COMMIT)되므로 @TransactionalEventListener 어노테이션을 사용한다.
     */
    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, classes = {OrderCompleteEvent.class})
    public void handle(OrderCompleteEvent event) {
        log.info("[INFO] 주문 완료 이벤트 처리 [Order ID: {}]", event.getOrderId());

        OrderCompleteMailDto mailTypeDto = OrderCompleteMailDto.create(event.getUserName(), event.getUserProfileName(), event.getUserProfileEmail(), event.getOrderName(), event.getOrderNumber(), event.getOrderPaymentGatewayMethod(), event.getOrderPaymentAmount(), event.getOrderPaymentProductAmount(), event.getOrderPaymentProductDiscountAmount());

        mailService.send(MailType.ORDER_COMPLETE_MAIL, mailTypeDto);
    }

    /**
     * 주문 취소 이벤트에 의한 메일 발송
     * - 외부 서비스를 사용하므로 비동기 처리한다.
     * - 기존 트랜잭션이 커밋된 후에 실행(AFTER_COMMIT)되므로 @TransactionalEventListener 어노테이션을 사용한다.
     */
    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, classes = {OrderCancelEvent.class})
    public void handle(OrderCancelEvent event) {
        log.info("[INFO] 주문 취소 이벤트 처리 [Order ID: {}]", event.getOrderId());

        OrderCancelMailDto mailTypeDto = OrderCancelMailDto.create(event.getUserName(), event.getUserProfileName(), event.getUserProfileEmail(), event.getOrderName(), event.getOrderNumber(), event.getOrderStateType());

        mailService.send(MailType.ORDER_CANCEL_MAIL, mailTypeDto);
    }
}