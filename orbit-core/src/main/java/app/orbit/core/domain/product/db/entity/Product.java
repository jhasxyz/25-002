package app.orbit.core.domain.product.db.entity;

import app.orbit.core.AppStatic;
import app.orbit.core.domain.product.db.ProductValidator;
import app.orbit.core.domain.product.db.entity.type.ProductSaleStateType;
import app.orbit.core.domain.product.db.entity.type.ProductSaleStockStateType;
import app.orbit.core.domain.product.db.entity.type.ProductSaleType;
import app.orbit.core.domain.product.db.entity.type.ProductStateType;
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
 * 상품 클래스
 */
@Getter
@Entity
@Table(
    name = "product",
    indexes = {
        // @Index(name = "product_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "product_uk_1", columnNames = {"name", "product_group_id"}),
        // @UniqueConstraint(name = "product_uk_2", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Product extends AbstractEntity implements DomainEntity {

    /**
     * 상품 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 상품 이름
     */
    @Column(nullable = false)
    private String name;

    /**
     * 상품 안내
     */
    @Column(nullable = false)
    private String note;

    /**
     * 상품 안내 공지
     */
    @Column(nullable = false)
    private String notice;

    /**
     * 상품 가격
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "amount", column = @Column(name = "price", nullable = false)),
    })
    private Money price;

    /**
     * 상품 수량 [공급 수량]
     */
    @Column(nullable = false)
    private Integer quantity;

    /**
     * 상품 주문 수량
     */
    @Column(nullable = false)
    private Integer orderQuantity;

    /**
     * 상품 주문 수량 제한
     */
    @Column(nullable = false)
    private Integer orderQuantityLimit;

    /**
     * 상품 판매 유형
     */
    @Enumerated(value = EnumType.STRING)
    private ProductSaleType saleType;

    /**
     * 상품 판매 상태 유형
     */
    @Enumerated(value = EnumType.STRING)
    private ProductSaleStateType saleStateType;

    /**
     * 상품 판매 재고 상태 유형
     */
    @Enumerated(value = EnumType.STRING)
    private ProductSaleStockStateType saleStockStateType;

    /**
     * 상품 상태 유형
     */
    @Enumerated(value = EnumType.STRING)
    private ProductStateType stateType;

    /**
     * 상품 그룹
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private ProductGroup productGroup;

    /**
     * 상품 옵션 그룹 목록
     */
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "product")
    private final List<ProductOptionGroup> productOptionGroups = new ArrayList<>();

    /**
     * 상품을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public Product(ProductGroup productGroup, String name, String note, String notice, Money price, Integer quantity, Integer orderQuantity, Integer orderQuantityLimit, ProductSaleType saleType, ProductSaleStateType saleStateType, ProductSaleStockStateType saleStockStateType, ProductStateType stateType) {
        this.productGroup = productGroup;
        this.name = name;
        this.note = note;
        this.notice = notice;
        this.price = price;
        this.quantity = quantity;
        this.orderQuantity = orderQuantity;
        this.orderQuantityLimit = orderQuantityLimit;
        this.saleType = saleType;
        this.saleStateType = saleStateType;
        this.saleStockStateType = saleStockStateType;
        this.stateType = stateType;
    }

    /**
     * 상품을 생성한다.
     */
    public static Product create(ProductGroup productGroup, String name, String note, String notice, Money price, Integer quantity, Integer orderQuantityLimit, ProductSaleType saleType, ProductValidator productValidator) {
        Product product = Product.builder()
                .name(name)
                .note(note)
                .notice(notice)
                .price(price)
                .quantity(quantity)
                .orderQuantity(AppStatic.DEFAULT_ORDER_QUANTITY)
                .orderQuantityLimit(orderQuantityLimit)
                .saleType(saleType)
                .saleStateType(ProductSaleStateType.SALE)
                .saleStockStateType(ProductSaleStockStateType.get(quantity, AppStatic.DEFAULT_ORDER_QUANTITY))
                .stateType(ProductStateType.DISPLAYED)
                .productGroup(productGroup)
                .build();

        productValidator.validateProductCreate(product);

        return product;
    }

    /**
     * 옵션 그룹을 추가한다.
     */
    public void apply(OptionGroup optionGroup) {
        // 이미 판매된 상품은 옵션 그룹을 추가할 수 없다.
        if (this.isQuantityReduced()) {
            throw new ProductException(ProductExceptionResultType.OPTION_GROUP_NOT_APPLICABLE);
        }

        // 동일한 옵션 그룹을 추가할 수 없다.
        if (this.hasOptionGroup(optionGroup.getId())) {
            throw new ProductException(ProductExceptionResultType.OPTION_GROUP_ALREADY_APPLIED);
        }

        this.productOptionGroups.add(ProductOptionGroup.create(this, optionGroup));
    }

    /**
     * [완성]
     */
    public void applyCancel(OptionGroup optionGroup) {
        // 이미 판매된 상품은 옵션 그룹을 추가할 수 없다.
        if (this.isQuantityReduced()) {
            throw new ProductException(ProductExceptionResultType.OPTION_GROUP_NOT_APPLICABLE);
        }

        ProductOptionGroup productOptionGroup = this.findItemOptionGroup(optionGroup);
        this.productOptionGroups.remove(productOptionGroup);
    }

    /**
     * [완성]
     */
    public ProductOptionGroup findItemOptionGroup(OptionGroup optionGroup) {
        return this.productOptionGroups.stream()
                .filter(productOptionGroup -> productOptionGroup.getOptionGroup().equals(optionGroup))
                .findAny()
                .orElseThrow(() -> new ProductException(ProductExceptionResultType.OPTION_GROUP_NOT_EXISTED));
    }

    /**
     * [완성]
     */
    public Boolean hasOptionGroup(Long optionGroupId) {
        return this.productOptionGroups.stream().anyMatch(productOptionGroup -> productOptionGroup.getOptionGroup().getId().equals(optionGroupId));
    }

    /**
     * [완성]
     */
    public void delete() {
        // 이미 판매된 상품은 옵션 그룹을 추가할 수 없다.
        if (this.isQuantityReduced()) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_NOT_DELETABLE);
        }

        this.stateType = ProductStateType.DELETED;
    }

    /**
     * [완성]
     */
    public void validateProductGroupId(Long productGroupId) {
        if (!this.getProductGroupId().equals(productGroupId)) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_NOT_IN_PRODUCT_GROUP);
        }
    }

    /**
     * [완성]
     */
    public void validateProductSaleType() {
        if (this.saleType.isPriceTicket()) { // 유료 티켓 검증
            // 유료 티켓 가격은 1,000원 이상만 허용된다.
            if (!this.price.isGreaterThanOrEqual(Money.create(AppStatic.PAYMENT_PRICE_MIN))) {
                throw new ProductException(ProductExceptionResultType.PRODUCT_PRICE_NOT_VALID);
            }
        } else if (this.saleType.isPriceFreeTicket()) { // 무료 티켓 검증
            // 무료 티켓 가격은 0원만 허용한다.
            if (!this.price.equals(Money.ZERO)) {
                throw new ProductException(ProductExceptionResultType.PRODUCT_PRICE_NOT_VALID);
            }
        }
    }

    /**
     * [완성]
     */
    public Boolean hasOption() {
        return !this.productOptionGroups.isEmpty();
    }

    /**
     * [완성]
     */
    public List<Long> getOptionGroupIds() {
        return this.productOptionGroups.stream().map(productOptionGroup -> productOptionGroup.getOptionGroup().getId()).sorted().toList();
    }

    /**
     * 수량 감소 여부를 확인한다.
     */
    public Boolean isQuantityReduced() {
        return !this.orderQuantity.equals(AppStatic.DEFAULT_ORDER_QUANTITY);
    }

    /**
     * [완성]
     * - 주문 시, 상품 주문 수량 수정
     */
    public void increaseOrderQuantity(Integer orderQuantity) {
        if (this.getCurrentQuantityLeft() < 0) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_ORDER_QUANTITY_NOT_VALID);
        }

        this.validateOrderQuantity(orderQuantity);
        this.orderQuantity = this.orderQuantity + orderQuantity;
        this.saleStockStateType = ProductSaleStockStateType.get(this.quantity, this.orderQuantity);
    }

    /**
     * [완성]
     * - 주문 취소 시, 상품 주문 수량 수정
     */
    public void decreaseOrderQuantity(Integer orderQuantity) {
        if (this.orderQuantity - orderQuantity < 0) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_ORDER_QUANTITY_NOT_VALID);
        }

        if (this.orderQuantity - orderQuantity > this.quantity) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_ORDER_QUANTITY_NOT_VALID);
        }

        this.orderQuantity = this.orderQuantity - orderQuantity;
        this.saleStockStateType = ProductSaleStockStateType.get(this.quantity, this.orderQuantity);
    }

    /**
     * [완성]
     */
    public void validateOrderQuantity(Integer orderQuantity) {
        if (orderQuantity > this.getCurrentQuantityLeft()) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_ORDER_QUANTITY_NOT_VALID);
        }
    }

    /**
     * [완성]
     */
    public void validateOrderQuantityLimit(Integer orderQuantity) {
        if (this.isOrderQuantityLimitExceeded(orderQuantity)) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_ORDER_QUANTITY_LIMIT_EXCEEDED);
        }
    }

    /**
     * [완성]
     */
    public Boolean isOrderQuantityLimitExceeded(Integer orderQuantity) {
        return orderQuantity > this.orderQuantityLimit;
    }

    /**
     * [완성]
     */
    public Boolean isSold() {
        return this.orderQuantity > 0;
    }

    /**
     * [완성]
     */
    public Boolean isCurrentQuantityLeft() {
        return (this.quantity - this.orderQuantity) > 0;
    }

    /**
     * [완성]
     */
    public Integer getCurrentQuantityLeft() {
        return this.quantity - this.orderQuantity;
    }

    /**
     * [완성]
     */
    public Long getProductGroupId() {
        return this.productGroup.getId();
    }
}