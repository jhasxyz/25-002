package app.orbit.core.domain.product.db.entity;

import app.orbit.core.AppStatic;
import app.orbit.core.domain.product.db.ProductValidator;
import app.orbit.core.domain.product.db.entity.type.OptionGroupStateType;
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
import java.util.ArrayList;
import java.util.List;

/**
 * 옵션 그룹 클래스
 */
@Getter
@Entity
@Table(
    name = "option_group",
    indexes = {
        // @Index(name = "option_group_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        // @UniqueConstraint(name = "option_group_uk_1", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OptionGroup extends AbstractEntity implements DomainEntity {

    /**
     * 옵션 그룹 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 옵션 그룹 이름
     */
    @Column(nullable = false)
    private String name;

    /**
     * 옵션 그룹 안내
     */
    @Column(nullable = false)
    private String note;

    /**
     * 옵션 그룹 안내 공지
     */
    @Column(nullable = false)
    private String notice;

    /**
     * 옵션 그룹 유형
     */
    @Enumerated(value = EnumType.STRING)
    private OptionGroupType type;

    /**
     * 옵션 그룹 상태 유형
     */
    @Enumerated(value = EnumType.STRING)
    private OptionGroupStateType stateType;

    /**
     * 상품 그룹
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private ProductGroup productGroup;

    /**
     * 옵션 목록
     */
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "optionGroup")
    private final List<Option> options = new ArrayList<>();

    /**
     * 옵션 그룹을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public OptionGroup(ProductGroup productGroup, String name, String note, String notice, OptionGroupType type, OptionGroupStateType stateType) {
        this.productGroup = productGroup;
        this.name = name;
        this.note = note;
        this.notice = notice;
        this.type = type;
        this.stateType = stateType;
    }

    /**
     * 옵션 그룹을 생성한다.
     */
    public static OptionGroup create(ProductGroup productGroup, String name, String note, String notice, OptionGroupType type, List<Option> options, ProductValidator productValidator) {
        OptionGroup optionGroup = OptionGroup.builder()
                .name(name)
                .note(note)
                .notice(notice)
                .type(type)
                .stateType(OptionGroupStateType.DISPLAYED)
                .productGroup(productGroup)
                .build();

        optionGroup.options.addAll(options);
        options.forEach(option -> option.updateOptionGroup(optionGroup));

        return optionGroup;
    }

    /**
     * 옵션을 추가한다.
     */
    public OptionGroup addOption(Money price) {
        OptionGroupType type = this.getType();

        if (type.isSingleCheck()) {
            // 단일 선택 유형의 가격은 0원을 지정할 수 없다.
            if (price.isLessThan(Money.ZERO)) {
                throw new ProductException(ProductExceptionResultType.OPTION_PRICE_NOT_VALID);
            }

            this.options.add(Option.create(this, AppStatic.Y, price));
            this.options.add(Option.create(this, AppStatic.N, Money.ZERO));
        } else if (type.isMultipleCheck()) {
            // ...
        }

        return this;
    }

    /**
     * 해당 상품 목록에서 옵션 그룹을 삭제한다.
     */
    public void deleteOptionGroup(List<Product> products) {
        if (this.isApplied(products)) {
            throw new ProductException(ProductExceptionResultType.OPTION_GROUP_NOT_DELETABLE);
        }

        this.stateType = OptionGroupStateType.DELETED;
    }

    /**
     * 옵션 목록을 확인한다.
     * - 유료 옵션을 확인한다.
     */
    public Boolean hasNotPriceFreeOption() {
        return this.options.stream().anyMatch(option -> option.getPrice().isGreaterThan(Money.ZERO));
    }

    /**
     * 해당 상품 목록의 옵션 그룹 적용 여부를 확인한다.
     */
    public Boolean isApplied(List<Product> products) {
        return products.stream()
                .map(product -> product.hasOptionGroup(this.id))
                .reduce(Boolean.FALSE, Boolean::logicalOr);
    }
}