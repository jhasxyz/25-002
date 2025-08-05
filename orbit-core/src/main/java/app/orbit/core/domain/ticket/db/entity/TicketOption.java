package app.orbit.core.domain.ticket.db.entity;

import app.orbit.core.domain.order.db.entity.OrderProductOption;
import app.orbit.core.domain.product.db.entity.Option;
import app.orbit.core.global.db.rds.entity.AbstractEntity;
import app.orbit.core.global.db.rds.meta.DomainEntity;
import app.orbit.core.global.db.rds.model.Money;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 티켓 옵션 클래스
 */
@Getter
@Entity
@Table(
    name = "ticket_option",
    indexes = {
        // @Index(name = "ticket_option_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "ticket_option_uk_1", columnNames = {"ticket_id", "option_id"}),
        // @UniqueConstraint(name = "ticket_option_uk_2", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TicketOption extends AbstractEntity implements DomainEntity {

    /**
     * 티켓 옵션 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 티켓 옵션 선택 [Y/N]
     */
    @Column(nullable = false)
    private String choice;

    /**
     * 티켓 옵션 선택 가격 [Y = ?/N = 0]
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "choice_price", nullable = false)),
    })
    private Money choicePrice;

    /**
     * 티켓
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private Ticket ticket;

    /**
     * 옵션
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private Option option;

    /**
     * 티켓 옵션을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public TicketOption(Ticket ticket, Option option, String choice, Money choicePrice) {
        this.ticket = ticket;
        this.option = option;
        this.choice = choice;
        this.choicePrice = choicePrice;
    }

    /**
     * 티켓 옵션을 생성한다.
     */
    public static TicketOption create(Ticket ticket, OrderProductOption orderProductOption) {
        return TicketOption.builder()
                .ticket(ticket)
                .option(orderProductOption.getOption())
                .choice(orderProductOption.getChoice())
                .choicePrice(orderProductOption.getChoicePrice())
                .build();
    }

    /**
     * 티켓을 수정한다.
     */
    public void updateTicket(Ticket ticket) {
        this.ticket = ticket;
    }
}