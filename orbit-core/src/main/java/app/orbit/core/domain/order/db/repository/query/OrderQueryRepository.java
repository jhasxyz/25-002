package app.orbit.core.domain.order.db.repository.query;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.repository.querydsl.OrderQuerydslRepository;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 주문 쿼리 인터페이스
 */
public interface OrderQueryRepository extends JpaRepository<Order, Long>, OrderQuerydslRepository {
    // ...
}