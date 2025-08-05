package app.orbit.core.domain.product.db.entity;

import app.orbit.core.global.db.rds.entity.AbstractEntity;
import app.orbit.core.global.db.rds.meta.DomainEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 상품 옵션 그룹 클래스
 */
@Getter
@Entity
@Table(
    name = "product_option_group",
    indexes = {
        // @Index(name = "product_option_group_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "product_option_group_uk_1", columnNames = {"product_id", "option_group_id"}),
        // @UniqueConstraint(name = "product_option_group_uk_2", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ProductOptionGroup extends AbstractEntity implements DomainEntity {

    /**
     * 상품 옵션 그룹 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 상품
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private Product product;

    /**
     * 옵션 그룹
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private OptionGroup optionGroup;

    /**
     * 상품 옵션 그룹을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public ProductOptionGroup(Product product, OptionGroup optionGroup) {
        this.product = product;
        this.optionGroup = optionGroup;
    }

    /**
     * 상품 옵션 그룹을 생성한다.
     */
    public static ProductOptionGroup create(Product product, OptionGroup optionGroup) {
        return ProductOptionGroup.builder()
                .product(product)
                .optionGroup(optionGroup)
                .build();
    }
}