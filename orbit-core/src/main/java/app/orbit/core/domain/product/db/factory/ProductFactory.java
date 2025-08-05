package app.orbit.core.domain.product.db.factory;

import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.product.db.ProductValidator;
import app.orbit.core.domain.product.db.entity.*;
import app.orbit.core.domain.product.db.factory.payload.*;
import app.orbit.core.global.db.rds.model.Money;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.util.ArrayList;

/**
 * 상품 관련 팩토리 클래스
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ProductFactory {
    private final ProductValidator productValidator;

    /**
     * 상품으로 변환한다.
     */
    public Product toProduct(ProductGroup productGroup, ProductCreateDto productDto) {
        return Product.create(productGroup, productDto.name(), productDto.note(), productDto.notice(), Money.create(productDto.price()), productDto.quantity(), productDto.orderQuantityLimit(), productDto.saleType(), productValidator);
    }

    /**
     * 상품 그룹으로 변환한다.
     */
    public ProductGroup toProductGroup(Partner partner, ProductGroupCreateDto productGroupDto) {
        return ProductGroup.create(partner, productGroupDto.programName(), productGroupDto.programTime(), productGroupDto.programPeriodStartDate(), productGroupDto.programPeriodStopDate(), productGroupDto.type(), productValidator);
    }

    /**
     * 상품 장소로 변환한다.
     */
    public ProductPlace toProductPlace(ProductPlaceChangeDto productPlaceDto) {
        return ProductPlace.create(productPlaceDto.name(), productPlaceDto.address(), productPlaceDto.latitude(), productPlaceDto.longitude());
    }

    /**
     * 상품 프로그램으로 변환한다.
     */
    public ProductProgram toProductProgram(ProductProgramChangeDto productProgramDto) {
        return ProductProgram.create(productProgramDto.name(), productProgramDto.time(), productProgramDto.periodStartDate(), productProgramDto.periodStopDate());
    }

    /**
     * 상품 프로그램 상세로 변환한다.
     */
    public ProductProgramDetail toProductProgramDetail(ProductProgramDetailChangeDto productProgramDetailDto) {
        return ProductProgramDetail.create(productProgramDetailDto.post(), productProgramDetailDto.posterImage());
    }

    /**
     * 옵션 그룹으로 변환한다.
     */
    public OptionGroup toOptionGroup(ProductGroup productGroup, OptionGroupCreateDto optionGroupDto) {
        return OptionGroup.create(productGroup, optionGroupDto.name(), optionGroupDto.note(), optionGroupDto.notice(), optionGroupDto.type(), new ArrayList<>(), productValidator).addOption(Money.create(optionGroupDto.price()));
    }
}