package app.orbit.core.global.infrastructure.aws.ses.service;

import app.orbit.core.global.infrastructure.aws.ses.payload.MailDto;

public interface AwsSesService {

    /**
     * 메일을 발송한다.
     */
    void sendMail(
        MailDto mailDto
    );

    /**
     * 첨부 파일 메일을 발송한다.
     */
    void sendRawMail(
        MailDto mailDto
    );
}