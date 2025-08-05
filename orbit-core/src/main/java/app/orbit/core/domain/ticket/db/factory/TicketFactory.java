package app.orbit.core.domain.ticket.db.factory;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.entity.OrderProduct;
import app.orbit.core.domain.ticket.db.entity.Ticket;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.util.Collection;
import java.util.List;

/**
 * 티켓 관련 팩토리 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class TicketFactory {

    /**
     * 티켓 목록으로 변환한다.
     */
    public List<Ticket> toTickets(Order order) {
        List<OrderProduct> orderProducts = order.getOrderProducts();

        return orderProducts.stream()
                .map(orderProduct -> {
                    orderProduct.getProduct().increaseOrderQuantity(orderProduct.getQuantity());
                    return Ticket.createAll(order, orderProduct);
                })
                .flatMap(Collection::stream)
                .toList();
    }
}