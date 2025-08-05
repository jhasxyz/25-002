package app.orbit.core.global.infrastructure.aws.ses.service.logic;

import app.orbit.core.global.infrastructure.aws.ses.payload.MailDto;
import app.orbit.core.global.infrastructure.aws.ses.service.AwsSesService;
import jakarta.activation.DataHandler;
import jakarta.activation.DataSource;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import jakarta.mail.util.ByteArrayDataSource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.services.ses.SesClient;
import software.amazon.awssdk.services.ses.model.*;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Properties;

@Slf4j
@Service
@RequiredArgsConstructor
public class AwsSesServiceLogic implements AwsSesService {
    private final SesClient awsSesClient;

    /**
     * 메일을 발송한다.
     */
    public void sendMail(MailDto mailDto) {
        SendEmailRequest.Builder sendEmailRequestBuilder = SendEmailRequest.builder();
        sendEmailRequestBuilder.destination(Destination.builder().toAddresses(mailDto.receiver()).build());
        sendEmailRequestBuilder.message(this.createMessage(mailDto.title(), mailDto.content())).source(mailDto.sender()).build();

        awsSesClient.sendEmail(sendEmailRequestBuilder.build());
    }

    /**
     * 메일을 발송한다.
     */
    public void sendRawMail(MailDto mailDto) {
        Session session = Session.getDefaultInstance(new Properties());
        MimeMessage mimeMessage = new MimeMessage(session);
        MimeMultipart mimeMultipart = new MimeMultipart("mixed"); // [alternative: 텍스트, mixed: 텍스트 + 파일]

        try {
            this.setMailTitle(mailDto, mimeMessage);
            mimeMessage.setContent(mimeMultipart);
            this.setMailContent(mailDto, mimeMultipart);
            this.setMailAttachments(mailDto, mimeMultipart);
        } catch (MessagingException e) {
            log.info(e.toString());
        }

        try {
            awsSesClient.sendRawEmail(createSendRawEmailRequest(mimeMessage));
        } catch (Exception e) {
            log.info(e.toString());
        }
    }

    /**
     * 메일 요청을 생성한다.
     */
    private static SendRawEmailRequest createSendRawEmailRequest(MimeMessage message) throws IOException, MessagingException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        message.writeTo(outputStream);
        RawMessage rawMessage = RawMessage.builder().data(SdkBytes.fromByteBuffer(ByteBuffer.wrap(outputStream.toByteArray()))).build();

        return SendRawEmailRequest.builder().rawMessage(rawMessage).build();
    }

    private Message createMessage(String title, String template) {
        return Message.builder()
                .subject(Content.builder().data(title).build())
                .body(Body.builder().html(builder -> builder.data(template)).build())
                .build();
    }

    /**
     * 메일 제목을 추가한다.
     */
    private void setMailTitle(MailDto mailDto, MimeMessage message) throws MessagingException {
        message.setSubject(mailDto.title(), "UTF-8");
        message.setFrom(new InternetAddress(mailDto.sender()));
        message.setRecipients(MimeMessage.RecipientType.TO, InternetAddress.parse(mailDto.receiver()));
    }

    /**
     * 메일 내용을 추가한다.
     */
    private void setMailContent(MailDto mailDto, MimeMultipart mimeMultipart) throws MessagingException {
        MimeBodyPart htmlPart = new MimeBodyPart();
        htmlPart.setContent(mailDto.content(), "text/html; charset=UTF-8");
        mimeMultipart.addBodyPart(htmlPart);
    }

    /**
     * 첨부 파일을 추가한다.
     */
    private void setMailAttachment(MailDto.MailAttachmentDto mailAttachmentDto, MimeMultipart mimeMultipart) {
        try {
            MimeBodyPart mimeBodyPart = new MimeBodyPart();
            DataSource dataSource = new ByteArrayDataSource(mailAttachmentDto.fileBytes(), mailAttachmentDto.fileType());
            mimeBodyPart.setDataHandler(new DataHandler(dataSource));
            mimeBodyPart.setFileName(mailAttachmentDto.fileName());
            mimeMultipart.addBodyPart(mimeBodyPart);
        } catch (Exception e) {
            log.info(e.toString());
        }
    }

    /**
     * 첨부 파일 목록을 추가한다.
     */
    private void setMailAttachments(MailDto mailDto, MimeMultipart mimeMultipart) {
        mailDto.attachments().forEach(mailAttachmentDto -> this.setMailAttachment(mailAttachmentDto, mimeMultipart));
    }
}