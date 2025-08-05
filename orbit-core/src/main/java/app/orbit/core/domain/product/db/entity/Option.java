package app.orbit.core.domain.product.db.entity;

import app.orbit.core.AppStatic;
import app.orbit.core.domain.product.db.entity.type.OptionGroupType;
import app.orbit.core.domain.product.exception.ProductException;
import app.orbit.core.domain.product.exception.type.ProductExceptionResultType;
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
 * 옵션 클래스
 */
@Getter
@Entity
@Table(
    name = "option",
    indexes = {
        // @Index(name = "option_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        // @UniqueConstraint(name = "option_uk_1", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Option extends AbstractEntity implements DomainEntity {

    /**
     * 옵션 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 옵션 이름 [Y/N]
     */
    @Column(nullable = false)
    private String name;

    /**
     * 옵션 가격 [Y = ?/N = 0]
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "price", nullable = false)),
    })
    private Money price;

    /**
     * 옵션 그룹
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private OptionGroup optionGroup;

    /**
     * 옵션을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public Option(OptionGroup optionGroup, String name, Money price) {
        this.optionGroup = optionGroup;
        this.name = name;
        this.price = price;
    }

    /**
     * 옵션을 생성한다.
     */
    public static Option create(OptionGroup optionGroup, String name, Money price) {
        return Option.builder()
                .optionGroup(optionGroup)
                .name(name)
                .price(price)
                .build();
    }

    /**
     * 옵션 이름을 검증한다.
     */
    public void validateName(String name) {
        OptionGroupType type = this.optionGroup.getType();

        if (type.isSingleCheck()) {
            // 단일 선택 유형의 옵션 이름은 Y 또는 N만 사용할 수 있다.
            if (!name.equals(AppStatic.Y) && !name.equals(AppStatic.N)) {
                throw new ProductException(ProductExceptionResultType.OPTION_NAME_NOT_VALID);
            }
        } else if (type.isMultipleCheck()) {
            // ...
        }
    }

    /**
     * 옵션 그룹을 수정한다.
     */
    public void updateOptionGroup(OptionGroup optionGroup) {
        this.optionGroup = optionGroup;
    }
}