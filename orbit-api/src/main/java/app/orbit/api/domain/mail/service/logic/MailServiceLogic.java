package app.orbit.api.domain.mail.service.logic;

import app.orbit.api.domain.mail.service.MailService;
import app.orbit.core.global.infrastructure.aws.s3.service.AwsS3Service;
import app.orbit.core.global.infrastructure.aws.ses.payload.MailAttachmentType;
import app.orbit.core.global.infrastructure.aws.ses.payload.MailDto;
import app.orbit.core.global.infrastructure.aws.ses.payload.MailType;
import app.orbit.core.global.infrastructure.aws.ses.payload.domain.SettlementMailDto;
import app.orbit.core.global.infrastructure.aws.ses.service.AwsSesService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

@Slf4j
@Component
@RequiredArgsConstructor
public class MailServiceLogic implements MailService {
    private final AwsS3Service awsS3Service;
    private final AwsSesService awsSesService;
    private final SpringTemplateEngine templateEngine;

    @Override
    public void send(MailType mailType, SettlementMailDto mailTypeDto) {
        String mailReceiver = mailTypeDto.partner().profileEmail();
        String mailTitle = String.format("%s (%s)", MailType.SETTLEMENT_MAIL.getMailTitle(), mailTypeDto.productGroup().programName());
        String mailTemplate = mailType.getMailTemplate();

        Context mailTemplateContext = new Context();
        mailTemplateContext.setVariable("data", mailTypeDto);

        MailDto mailDto = MailDto.create(mailTitle, mailReceiver, templateEngine.process(mailTemplate, mailTemplateContext));
        mailDto.addAttachment(this.getSettlementDocumentFile(mailTypeDto.productGroup()));
        mailDto.addAttachment(this.getSettlementOrderDocumentFile(mailTypeDto.productGroup()));

        awsSesService.sendRawMail(mailDto);
    }

    private MailDto.MailAttachmentDto getSettlementDocumentFile(SettlementMailDto.ProductGroupDto productGroupDto) {
        String fileName = String.format("%s_%s", productGroupDto.programName(), MailAttachmentType.SETTLEMENT_DOCUMENT_PDF_FILE.getContent());
        String fileType = MailAttachmentType.SETTLEMENT_DOCUMENT_PDF_FILE.getContentType();

        return MailDto.MailAttachmentDto.create(fileName, fileType, awsS3Service.downloadSettlementPortableDocumentFormatFile(productGroupDto.id()));
    }

    private MailDto.MailAttachmentDto getSettlementOrderDocumentFile(SettlementMailDto.ProductGroupDto productGroupDto) {
        String fileName = String.format("%s_%s", productGroupDto.programName(), MailAttachmentType.SETTLEMENT_ORDER_DOCUMENT_EXCEL_FILE.getContent());
        String fileType = MailAttachmentType.SETTLEMENT_ORDER_DOCUMENT_EXCEL_FILE.getContentType();

        return MailDto.MailAttachmentDto.create(fileName, fileType, awsS3Service.downloadSettlementOrderExcelSheetDocumentFormatFile(productGroupDto.id()));
    }
}