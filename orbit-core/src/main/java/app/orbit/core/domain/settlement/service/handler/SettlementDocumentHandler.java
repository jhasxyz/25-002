package app.orbit.core.domain.settlement.service.handler;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.settlement.db.entity.SettlementGroup;
import app.orbit.core.domain.settlement.dto.SettlementDocumentDto;
import app.orbit.core.domain.settlement.dto.SettlementOrderDocumentDto;
import app.orbit.core.domain.settlement.service.helper.SettlementDocumentFormatRender;
import app.orbit.core.domain.settlement.service.helper.SettlementOrderDocumentFormatRender;
import app.orbit.core.global.infrastructure.HtmlTemplateType;
import app.orbit.core.global.infrastructure.aws.s3.service.AwsS3Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class SettlementDocumentHandler {
    private final AwsS3Service awsS3Service;
    private final SpringTemplateEngine templateEngine;
    private final SettlementDocumentFormatRender settlementDocumentFormatRender;
    private final SettlementOrderDocumentFormatRender settlementOrderDocumentFormatRender;

    /**
     * 정산 문서 파일을 업로드한다.
     */
    public void uploadSettlementDocumentFile(SettlementGroup settlementGroup) {
        SettlementDocumentDto settlementDocumentDto = SettlementDocumentDto.create(settlementGroup, LocalDate.now(), settlementGroup.getProductGroup().getProductProgram().getPeriod().getStopDate().plusDays(6L));

        Context context = new Context();
        context.setVariable("data", settlementDocumentDto);

        ByteArrayOutputStream outputStream = settlementDocumentFormatRender.create(templateEngine.process(HtmlTemplateType.SETTLEMENT_DOCUMENT_FILE.getContent(), context));
        awsS3Service.uploadSettlementPortableDocumentFormatFile(settlementGroup.getProductGroup().getId(), outputStream);
    }

    /**
     * 정산 주문 문서 파일을 업로드한다.
     */
    public void uploadSettlementOrderDocumentFile(ProductGroup productGroup, List<Order> orders) {
        List<SettlementOrderDocumentDto> settlementOrderDocumentDtos = orders.stream().filter(order -> order.getStateType().isOrderCompleted()).map(SettlementOrderDocumentDto::create).toList();
        awsS3Service.uploadSettlementOrderExcelSheetDocumentFormatFile(productGroup.getId(), settlementOrderDocumentFormatRender.create(settlementOrderDocumentDtos));
    }
}