package app.orbit.core.global.infrastructure.aws.ses.payload;

import app.orbit.core.AppStatic;
import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 메일
 * @param title 메일 제목
 * @param sender 발신자 메일
 * @param receiver 수신자 메일
 * @param content 메일 내용 ["templateEngine.process("xxx", new Context())" 메소드를 사용해서 HTML 템플릿을 파싱한 값을 넣어야 한다.]
 * @param attachments 메일 첨부 파일 목록
 */
public record MailDto(
    String title,
    String sender,
    String receiver,
    String content,
    List<MailAttachmentDto> attachments
) implements ServerPayload, Serializable {

    /**
     * 메일을 생성한다.
     */
    public static MailDto create(String title, String receiver) {
        return new MailDto(title, AppStatic.USER_MASTER_MAIL, receiver, "", new ArrayList<>());
    }

    /**
     * 메일을 생성한다.
     */
    public static MailDto create(String title, String receiver, String content) {
        return new MailDto(title, AppStatic.USER_MASTER_MAIL, receiver, content, new ArrayList<>());
    }

    /**
     * 메일 첨부 파일을 추가한다.
     */
    public void addAttachment(MailAttachmentDto mailAttachmentDto) {
        this.attachments.add(mailAttachmentDto);
    }

    /**
     * 메일 첨부 파일
     * @param fileName 첨부 파일 이름 [xxx.pdf, ...]
     * @param fileType 첨부 파일 유형 [application/pdf, ...]
     * @param fileBytes
     */
    public record MailAttachmentDto(
        String fileName,
        String fileType,
        byte[] fileBytes
    ) implements ServerPayload, Serializable {

        /**
         * 메일 첨부 파일을 생성한다.
         */
        public static MailDto.MailAttachmentDto create(String fileName, String fileType, byte[] fileBytes) {
            return new MailDto.MailAttachmentDto(
                    fileName,
                    fileType,
                    fileBytes
            );
        }
    }
}