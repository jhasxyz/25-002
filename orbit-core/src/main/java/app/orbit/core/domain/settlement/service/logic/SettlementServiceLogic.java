package app.orbit.core.domain.settlement.service.logic;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.entity.type.OrderStateType;
import app.orbit.core.domain.order.db.repository.OrderQuery;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.settlement.db.entity.Settlement;
import app.orbit.core.domain.settlement.db.entity.SettlementGroup;
import app.orbit.core.domain.settlement.service.SettlementService;
import app.orbit.core.domain.settlement.db.repository.SettlementGroupQuery;
import app.orbit.core.domain.settlement.db.repository.SettlementQuery;
import app.orbit.core.global.db.rds.model.Money;
import app.orbit.core.global.infrastructure.payment.client.OuterPaymentSettlementGetClient;
import app.orbit.core.global.infrastructure.payment.payload.response.OuterPaymentSettlementResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * 정산 서비스 클래스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SettlementServiceLogic implements SettlementService {
    private final OrderQuery orderQuery;
    private final SettlementQuery settlementQuery;
    private final SettlementGroupQuery settlementGroupQuery;
    private final OuterPaymentSettlementGetClient outerPaymentSettlementGetClient;

    @Override
    @Transactional
    public void createSettlement(ProductGroup productGroup) {
        // 정산 목록을 가져온다.
        // List<Settlement> settlements = this.getOuterPaymentSettlements(productGroup);
        // 정산 목록을 생성한다. [테스트 결제 환경 기준]
        List<Settlement> settlements = this.createSettlements(productGroup);

        // 정산 목록을 생성한다.
        settlementQuery.querySaveAll(settlements);
    }

    @Override
    @Transactional
    public void createSettlementGroup(ProductGroup productGroup, List<Order> orders) {
        // 해당 상품 그룹의 거래 내역을 가져온다.
        List<Settlement> settlements = settlementQuery.queryGetSettlementsByProductGroupId(productGroup.getId());

        // 총 판매 금액을 가져온다.
        Money totalSalesAmount = this.getTotalSalesAmount(orders);
        // 총 결제 금액을 가져온다.
        Money totalPaymentAmount = this.getTotalPaymentAmount(orders);
        // 총 결제 할인 금액을 가져온다.
        Money totalPaymentDiscountAmount = this.getTotalPaymentDiscountAmount(orders);
        // 수수료 금액을 가져온다.
        Money chargeAmount = this.getChargeAmount();
        // 결제 대행 수수료 금액을 가져온다.
        Money paymentGatewayChargeAmount = this.getPaymentGatewayChargeAmount(settlements, totalPaymentAmount);
        // 결제 대행 수수료 부가세 금액을 가져온다.
        Money paymentGatewayChargeVatAmount = this.getPaymentGatewayChargeVatAmount(paymentGatewayChargeAmount);
        // 총 정산 금액을 가져온다.
        Money totalAmount = this.getTotalAmount(totalPaymentAmount, paymentGatewayChargeAmount, paymentGatewayChargeVatAmount);

        // 정산 그룹을 생성한다.
        settlementGroupQuery.querySave(SettlementGroup.create(productGroup, totalAmount, totalSalesAmount, totalPaymentAmount, totalPaymentDiscountAmount, chargeAmount, paymentGatewayChargeAmount, paymentGatewayChargeVatAmount));
    }

    /**
     * 판매 금액 합계를 가져온다.
     * - 결제 완료 상태의 주문을 기준으로 금액 합계를 가져온다.
     */
    private Money getTotalSalesAmount(List<Order> orders) {
        return orders.stream().filter(order -> order.getStateType().isPayCompleted()).map(order -> order.getPayment().getProductAmount()).reduce(Money.ZERO, Money::plus);
    }

    /**
     * 정산 금액을 가져온다.
     * - 정산 금액 = 결제 금액 - (PG 결제 수수료 + PG 결제 수수료 부가세)
     */
    private Money getTotalAmount(Money totalPaymentAmount, Money paymentGatewayChargeAmount, Money paymentGatewayChargeVatAmount) {
        return totalPaymentAmount.minus(paymentGatewayChargeAmount.plus(paymentGatewayChargeVatAmount));
    }

    /**
     * 결제 금액을 가져온다.
     * - 결제 완료 상태의 주문을 기준으로 금액 합계를 가져온다.
     */
    private Money getTotalPaymentAmount(List<Order> orders) {
        return orders.stream().filter(order -> order.getStateType() == OrderStateType.PAY_COMPLETED).map(order -> order.getPayment().getAmount()).reduce(Money.ZERO, Money::plus);
    }

    /**
     * 결제 할인 금액을 가져온다.
     * - 결제 완료 상태의 주문을 기준으로 금액 합계를 가져온다.
     */
    private Money getTotalPaymentDiscountAmount(List<Order> orders) {
        return orders.stream().filter(order -> order.getStateType() == OrderStateType.PAY_COMPLETED).map(order -> order.getPayment().getProductDiscountAmount()).reduce(Money.ZERO, Money::plus);
    }

    /**
     * 정산 금액 합계를 가져온다.
     * - 결제 대행사 결제 내역을 기준으로 금액 합계를 계산한다.
     */
    private Money getSettlementAmountSum(List<Settlement> settlements) {
        return settlements.stream().map(Settlement::getAmount).reduce(Money.ZERO, Money::plus);
    }

    /**
     * 정산 결제 금액 합계를 가져온다.
     * - 결제 대행사 결제 내역을 기준으로 금액 합계를 계산한다.
     */
    private Money getSettlementPaymentAmountSum(List<Settlement> settlements) {
        return settlements.stream().map(Settlement::getPaymentAmount).reduce(Money.ZERO, Money::plus);
    }

    /**
     * 수수료 금액을 가져온다.
     */
    private Money getChargeAmount() {
        return Money.ZERO;
    }

    /**
     * 결제 대행 결제 수수료 금액을 가져온다.
     */
    private Money getPaymentGatewayChargeAmount(List<Settlement> settlements, Money paymentAmount) {
        return paymentAmount.minus(this.getSettlementAmountSum(settlements));
    }

    /**
     * 결제 대행 결제 수수료 부가세 금액을 가져온다.
     */
    private Money getPaymentGatewayChargeVatAmount(Money paymentGatewayChargeAmount) {
        return Money.create(paymentGatewayChargeAmount.multiply(0.1).longValue());
    }

    /**
     * 결제 대행사의 정산 목록을 조회한다.
     */
    private List<Settlement> getOuterPaymentSettlements(ProductGroup productGroup) {
        List<String> paymentGatewayKeys = this.getPaymentGatewayKey(productGroup.getId());
        List<OuterPaymentSettlementResponseDto> outerPaymentSettlementDtos = this.getOuterPaymentsSettlementResultDtos(productGroup);

        return outerPaymentSettlementDtos.stream()
                .filter(outerPaymentSettlementDto -> paymentGatewayKeys.contains(outerPaymentSettlementDto.paymentKey()))
                .map(outerPaymentSettlementDto -> Settlement.create(productGroup, outerPaymentSettlementDto))
                .toList();
    }

    /**
     * 결제 대행 키 목록을 가져온다.
     * - 유료 결제 건만 필터링한다.
     */
    private List<String> getPaymentGatewayKey(Long productGroupId) {
        return orderQuery.queryGetOrdersByProductGroupId(productGroupId).stream()
                .filter(Order::isPaymentRequired)
                .map(order -> order.getPaymentGateway().getKey())
                .toList();
    }

    /**
     * [Fix]
     */
    private List<OuterPaymentSettlementResponseDto> getOuterPaymentsSettlementResultDtos(ProductGroup productGroup) {
        return outerPaymentSettlementGetClient.execute(1, 5000, "soldDate", productGroup.getProductProgram().getPeriod().getStartDate(), productGroup.getProductProgram().getPeriod().getStopDate());
    }

    /**
     * 정산 목록을 생성한다. [테스트 결제 환경 기준]
     */
    private List<Settlement> createSettlements(ProductGroup productGroup) {
        // 결제 상태이면서 유료 결제인 주문 목록을 조회한다.
        List<Order> orders = orderQuery.queryGetOrdersByProductGroupId(productGroup.getId(), OrderStateType.PAY_COMPLETED).stream().filter(Order::isPaymentRequired).toList();

        return orders.stream().map(Settlement::create).toList();
    }
}