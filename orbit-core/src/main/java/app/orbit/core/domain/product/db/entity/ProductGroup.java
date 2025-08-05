package app.orbit.core.domain.product.db.entity;

import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.product.db.ProductValidator;
import app.orbit.core.domain.product.db.entity.type.ProductGroupStateType;
import app.orbit.core.domain.product.db.entity.type.ProductGroupType;
import app.orbit.core.domain.product.exception.ProductException;
import app.orbit.core.domain.product.exception.type.ProductExceptionResultType;
import app.orbit.core.global.db.rds.entity.AbstractEntity;
import app.orbit.core.global.db.rds.meta.DomainEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * 상품 그룹 클래스
 */
@Getter
@Entity
@Table(
    name = "product_group",
    indexes = {
        // @Index(name = "product_group_idx_1", columnList = "xxx ASC|DESC"),
    },
    uniqueConstraints = {
        // @UniqueConstraint(name = "product_group_uk_1", columnNames = {"xxx"}),
    }
)
@Accessors(chain = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ProductGroup extends AbstractEntity implements DomainEntity {

    /**
     * 상품 그룹 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 상품 장소
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "name", column = @Column(name = "place_name", nullable = true)),
        @AttributeOverride(name = "address", column = @Column(name = "place_address", nullable = true)),
        @AttributeOverride(name = "latitude", column = @Column(name = "place_latitude", nullable = true)),
        @AttributeOverride(name = "longitude", column = @Column(name = "place_longitude", nullable = true)),
    })
    private ProductPlace productPlace;

    /**
     * 상품 프로그램
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "name", column = @Column(name = "program_name", nullable = false)),
        @AttributeOverride(name = "time", column = @Column(name = "program_time", nullable = false)),
        @AttributeOverride(name = "period.startDate", column = @Column(name = "program_period_start_date", nullable = false)),
        @AttributeOverride(name = "period.stopDate", column = @Column(name = "program_period_stop_date", nullable = false)),
    })
    private ProductProgram productProgram;

    /**
     * 상품 프로그램 상세
     */
    @Embedded
    @AttributeOverrides(value = {
        @AttributeOverride(name = "post", column = @Column(name = "program_detail_post", nullable = true)),
        @AttributeOverride(name = "poster.image", column = @Column(name = "program_detail_poster_image", nullable = true)),
    })
    private ProductProgramDetail productProgramDetail;

    /**
     * 상품 그룹 유형
     */
    @Enumerated(value = EnumType.STRING)
    private ProductGroupType type;

    /**
     * 상품 그룹 상태 유형
     */
    @Enumerated(value = EnumType.STRING)
    private ProductGroupStateType stateType;

    /**
     * 파트너
     */
    @ManyToOne(fetch = FetchType.LAZY)
    private Partner partner;

    /**
     * 상품 목록
     */
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "productGroup")
    private final List<Product> products = new ArrayList<>();

    /**
     * 상품 그룹을 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public ProductGroup(Partner partner, ProductPlace productPlace, ProductProgram productProgram, ProductProgramDetail productProgramDetail, ProductGroupType type, ProductGroupStateType stateType) {
        this.partner = partner;
        this.productPlace = productPlace;
        this.productProgram = productProgram;
        this.productProgramDetail = productProgramDetail;
        this.type = type;
        this.stateType = stateType;
    }

    /**
     * 상품 그룹을 생성한다.
     */
    public static ProductGroup create(Partner partner, String programName, Integer programTime, LocalDate programPeriodStartDate, LocalDate programPeriodStopDate, ProductGroupType type, ProductValidator productValidator) {
        ProductProgram productProgram = ProductProgram.create(programName, programTime, programPeriodStartDate, programPeriodStopDate);
        ProductGroup productGroup = ProductGroup.builder()
                .partner(partner)
                .productProgram(productProgram)
                .type(type)
                .stateType(ProductGroupStateType.DISPLAY_PREPARING)
                .build();

        productValidator.validateProductGroupCreate(productGroup);

        return productGroup;
    }

    /**
     * [완성]
     */
    public LocalDate getProgramPeriodStartDate() {
        if (this.productProgram == null) return null;

        return this.productProgram.getPeriod().getStartDate();
    }

    /**
     * [완성]
     */
    public LocalDate getProgramPeriodStopDate() {
        if (this.productProgram == null) return null;

        return this.productProgram.getPeriod().getStopDate();
    }

    /**
     * [완성]
     */
    public Boolean isDisplayPreparing() {
        return this.stateType.isDisplayPreparing();
    }

    /**
     * [완성]
     */
    public Boolean isDisplayClosed() {
        return this.stateType.isDisplayClosed();
    }

    /**
     * [완성]
     */
    public void updateProductPlace(ProductPlace productPlace) {
        this.validateIsDisplayed();
        this.productPlace = productPlace;
    }

    /**
     * [완성]
     */
    public void updateProductProgram(ProductProgram productProgram) {
        this.validateIsDisplayed();
        this.productProgram = productProgram;
    }

    /**
     * [완성]
     */
    public void updateProductProgramDetail(ProductProgramDetail productProgramDetail) {
        this.productProgramDetail = productProgramDetail;
    }

    /**
     * [완성]
     */
    public void validateProgramPeriodStartDate() {
        if (this.getProgramPeriodStartDate().isBefore(LocalDate.now())) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_PROGRAM_PERIOD_NOT_VALID);
        }
    }

    /**
     * [완성]
     */
    public void validateHasProduct() {
        if (!this.hasProduct()) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_GROUP_NOT_CHANGE_DISPLAYED_STATE);
        }
    }

    /**
     * [완성]
     */
    public void validateHasPlace() {
        if (!this.hasProductPlace()) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_GROUP_NOT_CHANGE_DISPLAYED_STATE);
        }
    }

    /**
     * [완성]
     */
    public void validateHasProgram() {
        if (!this.hasProductProgram()) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_GROUP_NOT_CHANGE_DISPLAYED_STATE);
        }
    }

    /**
     * [완성]
     */
    public void validateHasProgramDetail() {
        if (!this.hasProductProgramDetail()) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_GROUP_NOT_CHANGE_DISPLAYED_STATE);
        }
    }

    /**
     * [완성]
     */
    public void validateIsDisplayed() {
        if (this.stateType.isDisplayed()) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_GROUP_NOT_CHANGEABLE_BY_DISPLAYED_STATE);
        }
    }

    /**
     * [완성]
     */
    public void validateIsNotDisplayed() {
        if (!this.stateType.isDisplayed()) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_GROUP_NOT_ACCESSIBLE_BY_DISPLAY_PREPARING_STATE);
        }
    }

    /**
     * [완성]
     */
    public void validateIsOrderableDateNotPassed() {
        if (!this.isBeforeProgramPeriodStopDate()) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_GROUP_ORDERABLE_DATE_ALREADY_PASSED);
        }
    }

    /**
     * [완성]
     */
    public Boolean isOrderRefundableDateNotPassed() {
        return LocalDate.now().isBefore(this.getOrderRefundableDate());
    }

    /**
     * [완성]
     */
    public LocalDate getOrderRefundableDate() {
        return this.productProgram.getPeriod().getStopDate().minusDays(1L);
    }

    /**
     * [완성]
     */
    public Boolean isBeforeProgramPeriodStartDate() {
        return LocalDate.now().isBefore(this.getProgramPeriodStartDate());
    }

    /**
     * [완성]
     */
    public Boolean isBeforeProgramPeriodStopDate() {
        return LocalDate.now().isBefore(this.getProgramPeriodStopDate());
    }

    /**
     * [완성]
     */
    public void updateState(ProductGroupStateType stateType) {
        if (stateType.isDisplayed()) {
            this.display();
        } else if (stateType.isDisplayClosed()) {
            this.closeDisplay();
        } else if (stateType.isSettling()) {
            this.settle();
        } else if (stateType.isDisplayPreparing()) {
            this.prepareDisplay();
        } else {
            throw new ProductException(ProductExceptionResultType.PRODUCT_GROUP_STATE_NOT_CHANGEABLE);
        }
    }

    /**
     * [완성]
     */
    public void prepareDisplay() {
        this.updateStateType(ProductGroupStateType.DISPLAY_PREPARING, ProductExceptionResultType.PRODUCT_GROUP_ALREADY_DISPLAY_PREPARING_STATE);
    }

    /**
     * [완성]
     */
    public void display() {
        this.validateHasPlace();
        this.validateHasProduct();
        this.validateHasProgram();
        this.validateHasProgramDetail();
        this.validateProgramPeriodStartDate();
        this.updateStateType(ProductGroupStateType.DISPLAYED, ProductExceptionResultType.PRODUCT_GROUP_ALREADY_DISPLAYED_STATE);
    }

    /**
     * [완성]
     */
    public void settle() {
        this.updateStateType(ProductGroupStateType.SETTLING, ProductExceptionResultType.PRODUCT_GROUP_ALREADY_SETTLING_STATE);
    }

    /**
     * [완성]
     */
    public void closeDisplay() {
        this.updateStateType(ProductGroupStateType.DISPLAY_CLOSED, ProductExceptionResultType.PRODUCT_GROUP_ALREADY_DISPLAY_CLOSED_STATE);
    }

    /**
     * [완성]
     */
    public void delete() {
        if (this.stateType.isDisplayed()) {
            throw new ProductException(ProductExceptionResultType.PRODUCT_GROUP_NOT_DELETE_BY_DISPLAYED_STATE);
        }

        this.updateStateType(ProductGroupStateType.DELETED, ProductExceptionResultType.PRODUCT_GROUP_ALREADY_DELETED_STATE);
    }

    /**
     * [완성]
     */
    private void updateStateType(ProductGroupStateType stateType, ProductExceptionResultType exceptionType) {
        if (this.stateType == stateType) {
            throw new ProductException(exceptionType);
        }

        this.stateType = stateType;
    }

    public Boolean hasProduct() {
        return !this.products.isEmpty();
    }

    /**
     * [완성]
     */
    public Boolean hasProductPlace() {
        return this.productPlace != null && this.productPlace.isEntityCreated();
    }

    /**
     * [완성]
     */
    public Boolean hasProductProgram() {
        return this.productProgram != null && this.productProgram.isEntityCreated();
    }

    /**
     * [완성]
     */
    public Boolean hasProductProgramDetail() {
        return this.productProgramDetail != null && this.productProgramDetail.isEntityCreated();
    }
}