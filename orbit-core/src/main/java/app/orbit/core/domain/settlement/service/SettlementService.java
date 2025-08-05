package app.orbit.core.domain.settlement.service;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import java.util.List;

/**
 * 정산 서비스 인터페이스
 */
public interface SettlementService {

    /**
     * 정산을 생성한다.
     */
    void createSettlement(
        ProductGroup productGroup
    );

    /**
     * 정산 그룹을 생성한다.
     */
    void createSettlementGroup(
        ProductGroup productGroup,
        List<Order> orders
    );
}