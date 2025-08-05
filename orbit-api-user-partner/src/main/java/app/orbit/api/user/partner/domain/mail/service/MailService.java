package app.orbit.api.user.partner.domain.mail.service;

import app.orbit.core.global.infrastructure.aws.ses.payload.MailType;
import app.orbit.core.global.infrastructure.aws.ses.payload.domain.*;

public interface MailService {

    /**
     * 회원 가입 메일을 발송한다.
     */
    void send(
        MailType mailType,
        UserCreateMailDto mailTypeDto
    );

    /**
     * 파트너 생성 메일을 발송한다.
     */
    void send(
        MailType mailType,
        PartnerCreateMailDto mailTypeDto
    );

    /**
     * 파트너 회원 생성 메일을 발송한다.
     */
    void send(
        MailType mailType,
        PartnerUserCreateMailDto mailTypeDto
    );

    /**
     * 주문 완료 메일을 발송한다.
     */
    void send(
        MailType mailType,
        OrderCompleteMailDto mailTypeDto
    );

    /**
     * 주문 취소 메일을 발송한다.
     */
    void send(
        MailType mailType,
        OrderCancelMailDto mailTypeDto
    );
}