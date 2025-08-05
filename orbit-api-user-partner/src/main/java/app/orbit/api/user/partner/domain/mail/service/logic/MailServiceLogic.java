package app.orbit.api.user.partner.domain.mail.service.logic;

import app.orbit.api.user.partner.domain.mail.service.MailService;
import app.orbit.core.global.infrastructure.aws.ses.payload.MailDto;
import app.orbit.core.global.infrastructure.aws.ses.payload.MailType;
import app.orbit.core.global.infrastructure.aws.ses.payload.domain.*;
import app.orbit.core.global.infrastructure.aws.ses.service.AwsSesService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

@Slf4j
@Service
@RequiredArgsConstructor
public class MailServiceLogic implements MailService {
    private final AwsSesService awsSesService;
    private final SpringTemplateEngine templateEngine;

    @Override
    public void send(MailType mailType, UserCreateMailDto mailTypeDto) {
        String mailReceiver = mailTypeDto.profileEmail();
        String mailTitle = mailType.getMailTitle();
        String mailTemplate = mailType.getMailTemplate();

        Context mailTemplateContext = new Context();
        mailTemplateContext.setVariable("data", mailTypeDto);

        awsSesService.sendMail(MailDto.create(mailTitle, mailReceiver, templateEngine.process(mailTemplate, mailTemplateContext)));
    }

    @Override
    public void send(MailType mailType, PartnerCreateMailDto mailTypeDto) {
        String mailReceiver = mailTypeDto.user().profileEmail();
        String mailTitle = mailType.getMailTitle();
        String mailTemplate = mailType.getMailTemplate();

        Context mailTemplateContext = new Context();
        mailTemplateContext.setVariable("data", mailTypeDto);

        awsSesService.sendMail(MailDto.create(mailTitle, mailReceiver, templateEngine.process(mailTemplate, mailTemplateContext)));
    }

    @Override
    public void send(MailType mailType, PartnerUserCreateMailDto mailTypeDto) {
        String mailReceiver = mailTypeDto.user().profileEmail();
        String mailTitle = mailType.getMailTitle();
        String mailTemplate = mailType.getMailTemplate();

        Context mailTemplateContext = new Context();
        mailTemplateContext.setVariable("data", mailTypeDto);

        awsSesService.sendMail(MailDto.create(mailTitle, mailReceiver, templateEngine.process(mailTemplate, mailTemplateContext)));
    }

    @Override
    public void send(MailType mailType, OrderCompleteMailDto mailTypeDto) {
        String mailReceiver = mailTypeDto.user().profileEmail();
        String mailTitle = mailType.getMailTitle();
        String mailTemplate = mailType.getMailTemplate();

        Context mailTemplateContext = new Context();
        mailTemplateContext.setVariable("data", mailTypeDto);

        awsSesService.sendMail(MailDto.create(mailTitle, mailReceiver, templateEngine.process(mailTemplate, mailTemplateContext)));
    }

    @Override
    public void send(MailType mailType, OrderCancelMailDto mailTypeDto) {
        String mailReceiver = mailTypeDto.user().profileEmail();
        String mailTitle = mailType.getMailTitle();
        String mailTemplate = mailType.getMailTemplate();

        Context mailTemplateContext = new Context();
        mailTemplateContext.setVariable("data", mailTypeDto);

        awsSesService.sendMail(MailDto.create(mailTitle, mailReceiver, templateEngine.process(mailTemplate, mailTemplateContext)));
    }
}