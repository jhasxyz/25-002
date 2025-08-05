package app.orbit.core.domain.settlement.service.helper;

import app.orbit.core.domain.settlement.dto.SettlementOrderDocumentDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class SettlementOrderDocumentFormatRender {
    private final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private final List<String> headerCellNames = List.of(
            "주문 번호", "주문 상태", "주문 회원", "주문 이름", "주문 수량",
            "주문 결제 방식", "주문 결제 금액", "주문 결제 일시", "주문 결제 취소 일시"
    );

    public ByteArrayOutputStream create(List<SettlementOrderDocumentDto> dtos) {
        try (XSSFWorkbook workbook = new XSSFWorkbook()) {
            // 엑셀 문서 시트를 생성한다.
            Sheet sheet = workbook.createSheet("주문 목록");

            // 엑셀 문서 시트의 헤더 셀 폰트를 지정한다.
            XSSFFont headerCellFont = workbook.createFont();
            headerCellFont.setFontName("Arial");
            headerCellFont.setFontHeightInPoints((short) 16);
            headerCellFont.setColor(IndexedColors.BLACK.getIndex());
            headerCellFont.setBold(true);

            // 엑셀 문서 시트의 헤더 셀 공통 스타일을 지정한다.
            CellStyle headerCellStyle = workbook.createCellStyle();
            headerCellStyle.setFont(headerCellFont);
            headerCellStyle.setFillForegroundColor(IndexedColors.WHITE.getIndex()); // 배경색을 선택하는 코드
            headerCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND); // 배경색을 지정하기 위한 코드
            headerCellStyle.setWrapText(true);  // 셀 너비를 초과할 경우 자동 개행 처리

            // RGB 값을 사용할 경우
            // XSSFCellStyle headerCellStyle = workbook.createCellStyle();
            // headerCellStyle.setFont(headerCellFont);
            // headerCellStyle.setFillForegroundColor(new XSSFColor(new byte[] {(byte) 192,(byte) 192,(byte) 192}, null));
            // headerCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            // 엑셀 문서 시트의 데이터 셀 폰트를 지정한다.
            XSSFFont dataCellFont = workbook.createFont();
            dataCellFont.setFontName("Arial");
            dataCellFont.setFontHeightInPoints((short) 16);
            dataCellFont.setColor(IndexedColors.BLACK.getIndex());
            dataCellFont.setBold(false);

            // 엑셀 문서 시트의 데이터 셀 공통 스타일을 지정한다.
            CellStyle dataCellStyle = workbook.createCellStyle();
            dataCellStyle.setFont(dataCellFont);
            dataCellStyle.setWrapText(true);  // 셀 너비를 초과할 경우 자동 개행 처리

            // 엑셀 문서 시트의 데이터 포맷을 지정한다.
            DataFormat dataFormat = workbook.createDataFormat();

            // 금액 데이터 포맷 [천 단위 쉼표 + 소수점 제외]
            CellStyle amountStyle = workbook.createCellStyle();
            amountStyle.setDataFormat(dataFormat.getFormat("#,##0"));

            // 수량 데이터 포맷 [정수 포맷]
            CellStyle quantityStyle = workbook.createCellStyle();
            quantityStyle.setDataFormat(dataFormat.getFormat("0"));

            // 날짜 데이터 포맷 [yyyy-MM-dd HH:mm:ss]
            CellStyle dateTimeStyle = workbook.createCellStyle();
            dateTimeStyle.setDataFormat(dataFormat.getFormat("yyyy-mm-dd hh:mm:ss"));

            // 엑셀 문서 시트의 셀 너비를 지정한다.
            for (int i = 0; i < headerCellNames.size(); i++) {
                sheet.setColumnWidth(i, 16 * 256); //  n * 256 [1글자 = 256]
            }

            // 엑셀 문서 시트의 헤더 행을 생성한다.
            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < headerCellNames.size(); i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headerCellNames.get(i));
                // 헤더 행에 공통 셀 스타일을 적용한다.
                cell.setCellStyle(headerCellStyle);
            }

            // 엑셀 문서 시트의 데이터 행을 생성한다.
            for (int i = 0; i < dtos.size(); i++) {
                SettlementOrderDocumentDto dto = dtos.get(i);
                Row row = sheet.createRow(i + 1);

                // row.createCell(0).setCellValue(dto.order().number());
                Cell orderNumberCell = row.createCell(0); orderNumberCell.setCellValue(dto.order().number());
                // row.createCell(1).setCellValue(dto.order().stateType().getContent());
                Cell orderStateCell = row.createCell(1); orderStateCell.setCellValue(dto.order().stateType().getContent());
                // row.createCell(2).setCellValue(dto.orderUser().name());
                Cell orderUserNameCell = row.createCell(2); orderUserNameCell.setCellValue(dto.orderUser().name());
                // row.createCell(3).setCellValue(dto.order().name());
                Cell orderNameCell = row.createCell(3); orderNameCell.setCellValue(dto.order().name());
                // row.createCell(4).setCellValue(dto.order().quantity());
                Cell orderQuantityCell = row.createCell(4); orderQuantityCell.setCellValue(dto.order().quantity()); orderQuantityCell.setCellStyle(quantityStyle);
                // row.createCell(5).setCellValue(dto.order().paymentGatewayMethod());
                Cell orderPaymentGatewayMethodCell = row.createCell(5); orderPaymentGatewayMethodCell.setCellValue(dto.order().paymentGatewayMethod());
                // row.createCell(6).setCellValue(dto.order().paymentAmount().toString());
                Cell paymentAmountCell = row.createCell(6); paymentAmountCell.setCellValue(dto.order().paymentAmount()); paymentAmountCell.setCellStyle(amountStyle);
                // row.createCell(7).setCellValue(this.formatDate(dto.order().payDateTime()));
                Cell orderPayDateTime = row.createCell(7); orderPayDateTime.setCellValue(this.formatDateTime(dto.order().payDateTime())); orderPayDateTime.setCellStyle(dateTimeStyle);
                // row.createCell(8).setCellValue(this.formatDate(dto.order().payCancelDateTime()));
                Cell orderPayCancelDateTime = row.createCell(8); orderPayCancelDateTime.setCellValue(this.formatDateTime(dto.order().payCancelDateTime())); orderPayCancelDateTime.setCellStyle(dateTimeStyle);

                // 데이터 행에 공통 셀 스타일을 적용한다.
                for (int j = 0; j < headerCellNames.size(); j++) {
                    row.getCell(j).setCellStyle(dataCellStyle);
                }
            }

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.write(outputStream);

            return outputStream;
        } catch (IOException e) {
            throw new UncheckedIOException("엑셀 생성 실패", e);
        }
    }

    private String formatDateTime(LocalDateTime dateTime) {
        return dateTime != null ? dateTime.format(dateTimeFormatter) : "";
    }
}