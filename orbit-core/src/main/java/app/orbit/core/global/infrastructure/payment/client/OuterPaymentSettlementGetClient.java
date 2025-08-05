package app.orbit.core.global.infrastructure.payment.client;

import app.orbit.core.global.infrastructure.payment.client.config.OuterPaymentSettlementGetClientConfig;
import app.orbit.core.global.infrastructure.payment.payload.response.OuterPaymentSettlementResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.time.LocalDate;
import java.util.List;

/**
 * 결제 정산 조회
 * <p>[<a href="https://docs.tosspayments.com/reference#정산-조회">토스페이 API</a>]</p>
 * <p>[<a href="https://docs.tosspayments.com/resources/glossary/settlement">토스페이 정산<a/>]</p>
 */
@FeignClient(
    url = "${app.toss-payment.url}",
    name = "outerPaymentSettlementGetClient",
    configuration = {OuterPaymentSettlementGetClientConfig.class}
)
public interface OuterPaymentSettlementGetClient {

    /**
     * 결제 정산 목록을 조회한다.
     * @param page 페이지 번호 [최소 값: 1]
     * @param size 페이지 크기 [기본 값: 100, 최대 값: 500]
     * @param dateType 기준 시점 유형 [기본 값: soldDate / soldDate(정산 매출일), paidOutDate(정산 지급일)]
     * @param startDate 기준 시작 시점 [yyyy-MM-dd(ISO 8601) 형식]
     * @param endDate 기준 마감 시점 [yyyy-MM-dd(ISO 8601) 형식]
     */
    @GetMapping(value = {"/v1/settlements"})
    List<OuterPaymentSettlementResponseDto> execute(
        @RequestParam(required = true) Integer page,
        @RequestParam(required = true) Integer size,
        @RequestParam(required = true) String dateType,
        @RequestParam(required = true) LocalDate startDate,
        @RequestParam(required = true) LocalDate endDate
    );
}