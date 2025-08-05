package app.orbit.api.domain.mail.service;

import app.orbit.core.global.infrastructure.aws.ses.payload.MailType;
import app.orbit.core.global.infrastructure.aws.ses.payload.domain.SettlementMailDto;

public interface MailService {

    /**
     * 정산 메일을 발송한다.
     */
    void send(
        MailType mailType,
        SettlementMailDto mailTypeDto
    );
}