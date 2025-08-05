package app.orbit.core.domain.ticket.db.entity;

import app.orbit.core.domain.order.db.entity.Order;
import app.orbit.core.domain.order.db.entity.OrderProduct;
import app.orbit.core.domain.ticket.db.entity.type.TicketStateType;
import app.orbit.core.domain.ticket.exception.TicketException;
import app.orbit.core.domain.ticket.exception.type.TicketExceptionResultType;
import app.orbit.core.domain.ticket.service.helper.TicketUtils;
import app.orbit.core.global.db.rds.entity.AbstractEntity;
import app.orbit.core.global.db.rds.meta.DomainEntity;
import app.orbit.core.global.db.rds.model.Money;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

/**
 * 티켓 클래스
 */
@Getter
@Entity
@Table(
    name = "ticket",
    indexes = {
        // @Index(name = "ticket_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "ticket_uk_1", columnNames = {"code"}),
        @UniqueConstraint(name = "ticket_uk_2", columnNames = {"number"}),
        // @UniqueConstraint(name = "ticket_uk_3", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Ticket extends AbstractEntity implements DomainEntity {

    /**
     * 티켓 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 티켓 코드
     */
    @Column(nullable = false)
    private String code;

    /**
     * 티켓 이름
     */
    @Column(nullable = false)
    private String name;

    /**
     * 티켓 번호
     */
    @Column(nullable = true)
    private String number;

    /**
     * 티켓 가격
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "price", nullable = false)),
    })
    private Money price;

    /**
     * 티켓 사용 시점
     */
    @Column(nullable = true)
    private LocalDateTime useDateTime;

    /**
     * 티켓 사용 취소 시점
     */
    @Column(nullable = true)
    private LocalDateTime useCancelDateTime;

    /**
     * 티켓 상태 유형
     */
    @Enumerated(value = EnumType.STRING)
    private TicketStateType stateType;

    /**
     * 주문
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private Order order;

    /**
     * 주문 상품
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private OrderProduct orderProduct;

    /**
     * 티켓 옵션 목록
     */
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "ticket")
    private final List<TicketOption> ticketOptions = new ArrayList<>();

    /**
     * 티켓 생성을 전처리한다.
     */
    @PrePersist
    public void prePersist() {
        this.code = TicketUtils.createTicketCode();
    }

    /**
     * 티켓 생성을 후처리한다.
     */
    @PostPersist
    public void postPersist() {
        this.number = TicketUtils.createTicketNumber(this.id);
    }

    /**
     * 티켓을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public Ticket(Order order, OrderProduct orderProduct, String name, Money price, LocalDateTime useDateTime, LocalDateTime useCancelDateTime, TicketStateType stateType) {
        this.order = order;
        this.orderProduct = orderProduct;
        this.name = name;
        this.price = price;
        this.useDateTime = useDateTime;
        this.useCancelDateTime = useCancelDateTime;
        this.stateType = stateType;
    }

    /**
     * 티켓을 생성한다.
     */
    public static Ticket create(Order order, OrderProduct orderProduct) {
        // 티켓을 생성한다.
        Ticket ticket = Ticket.builder()
                .order(order)
                .orderProduct(orderProduct)
                .name(orderProduct.getProduct().getName())
                .price(orderProduct.getPrice())
                .stateType(TicketStateType.ORDER_COMPLETED)
                .build();
        // 티켓 옵션 목록을 생성한다.
        List<TicketOption> ticketOptions =  orderProduct.getOrderProductOptions().stream().map(orderProductOption -> TicketOption.create(ticket, orderProductOption)).toList();
        // 티켓과 티켓 옵션 목록의 연관 관계를 지정한다.
        for (TicketOption ticketOption : ticketOptions) {
            ticket.addTicketOption(ticketOption);
        }

        return ticket;
    }

    /**
     * 티켓 목록을 생성한다.
     */
    public static List<Ticket> createAll(Order order, OrderProduct orderProduct) {
        return IntStream.range(0, orderProduct.getQuantity())
                .mapToObj(i -> Ticket.create(order, orderProduct))
                .toList();
    }

    /**
     * 옵션 목록 가격 합계를 가져온다.
     */
    public Money getOptionPriceSum() {
        return this.ticketOptions.stream().map(TicketOption::getChoicePrice).reduce(Money.ZERO, Money::plus);
    }

    /**
     * 티켓을 수정한다.
     * - 티켓을 취소한다.
     */
    public void updateByTicketCanceled() {
        if (!this.stateType.isOrderCompleted()) {
            throw new TicketException(TicketExceptionResultType.TICKET_NOT_CANCELABLE);
        }

        this.updateStateType(TicketStateType.ORDER_CANCELED);
    }

    /**
     * 티켓을 수정한다.
     * - 티켓을 사용한다.
     */
    public void updateByTicketUsed() {
        if (this.stateType.isOrderCanceled()) {
            throw new TicketException(TicketExceptionResultType.TICKET_NOT_USABLE);
        }

        if (this.stateType.isUsed()) {
            throw new TicketException(TicketExceptionResultType.TICKET_ALREADY_USED);
        }

        this.updateUseDateTime(LocalDateTime.now());
        this.updateStateType(TicketStateType.USED);
    }

    /**
     * 티켓을 수정한다.
     * - 티켓을 사용 취소한다.
     */
    public void updateByTicketUseCanceled() {
        if (!this.stateType.isUsed()) {
            throw new TicketException(TicketExceptionResultType.TICKET_NOT_CANCELABLE);
        }

        this.updateStateType(TicketStateType.ORDER_COMPLETED);
    }

    /**
     * 티켓 사용 시점을 수정한다.
     */
    public void updateUseDateTime(LocalDateTime useDateTime) {
        this.useDateTime = useDateTime;
    }

    /**
     * 티켓 상태 유형을 수정한다.
     */
    public void updateStateType(TicketStateType stateType) {
        this.stateType = stateType;
    }

    /**
     * 티켓 옵션을 추가한다.
     */
    public void addTicketOption(TicketOption ticketOption) {
        this.ticketOptions.add(ticketOption);
        ticketOption.updateTicket(this);
    }
}