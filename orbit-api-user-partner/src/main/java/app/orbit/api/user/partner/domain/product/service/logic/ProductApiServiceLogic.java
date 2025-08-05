package app.orbit.api.user.partner.domain.product.service.logic;

import app.orbit.api.user.partner.domain.product.payload.request.*;
import app.orbit.api.user.partner.domain.product.payload.response.*;
import app.orbit.api.user.partner.domain.product.service.ProductApiService;
import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.partner.db.repository.PartnerQuery;
import app.orbit.core.domain.product.db.entity.OptionGroup;
import app.orbit.core.domain.product.db.entity.Product;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.product.db.factory.ProductFactory;
import app.orbit.core.domain.product.service.OptionService;
import app.orbit.core.domain.product.service.ProductOptionService;
import app.orbit.core.domain.product.service.ProductService;
import app.orbit.core.domain.product.db.repository.OptionGroupQuery;
import app.orbit.core.domain.product.db.repository.ProductGroupQuery;
import app.orbit.core.domain.product.db.repository.ProductQuery;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.repository.UserQuery;
import app.orbit.core.global.dto.page.PageSliceResult;
import app.orbit.core.global.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductApiServiceLogic implements ProductApiService {
    private final UserQuery userQuery;
    private final PartnerQuery partnerQuery;
    private final OptionGroupQuery optionGroupQuery;
    private final ProductQuery productQuery;
    private final ProductGroupQuery productGroupQuery;
    private final OptionService optionService;
    private final ProductService productService;
    private final ProductOptionService productOptionService;
    private final ProductFactory productFactory;

    @Override
    @Transactional
    public ProductGroupPathGetResponseDto createProductGroup(ProductGroupCreateRequestDto productGroupDto) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByPartnerId(productGroupDto.partnerId());
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMaster(user.getId());
        // 상품 그룹을 생성한다.
        ProductGroup productGroup = productService.createProductGroup(productFactory.toProductGroup(partner, productGroupDto.toProductGroupCreateDto()));

        return ProductGroupPathGetResponseDto.create(productGroup);
    }

    @Override
    @Transactional
    public ProductGroupPathGetResponseDto createProduct(Long productGroupId, ProductCreateRequestDto productDto) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByProductGroupId(productGroupId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMembership(user.getId());
        // 상품 그룹을 조회한다.
        ProductGroup productGroup = productGroupQuery.queryGetProductGroupByProductGroupId(productGroupId);
        // 상품을 생성한다.
        Product product = productService.createProduct(productFactory.toProduct(productGroup, productDto.toProductCreateDto()));

        return ProductGroupPathGetResponseDto.create(product);
    }

    @Override
    @Transactional
    public ProductGroupPathGetResponseDto createOptionGroup(Long productGroupId, OptionGroupCreateRequestDto optionGroupDto) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByProductGroupId(productGroupId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMembership(user.getId());
        // 상품 그룹을 조회한다.
        ProductGroup productGroup = productGroupQuery.queryGetProductGroupByProductGroupId(productGroupId);
        // 옵션 그룹을 생성한다.
        OptionGroup optionGroup = optionService.createOptionGroup(productFactory.toOptionGroup(productGroup, optionGroupDto.toOptionGroupCreateDto()));

        return ProductGroupPathGetResponseDto.create(optionGroup);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductGroupCheckListGetResponseDto getProductGroupCheckList(Long productGroupId) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByProductGroupId(productGroupId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMembership(user.getId());
        // 상품 그룹을 조회한다.
        ProductGroup productGroup = productGroupQuery.queryGetProductGroupByProductGroupId(productGroupId);
        // 상품 그룹에 속한 상품 목록을 조회한다.
        List<Product> products = productQuery.queryGetProductsByProductGroupId(productGroup.getId());

        return ProductGroupCheckListGetResponseDto.create(productGroup, !products.isEmpty());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductGroupGetResponseDto getProductGroup(Long productGroupId) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByProductGroupId(productGroupId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMembership(user.getId());
        // 상품 그룹을 조회한다.
        ProductGroup productGroup = productGroupQuery.queryGetProductGroupByProductGroupId(productGroupId);

        return ProductGroupGetResponseDto.create(productGroup);
    }

    @Override
    @Transactional(readOnly = true)
    public PageSliceResult<ProductGroupListGetResponseDto> getProductGroupList(Pageable pageable) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 로그인 회원이 속한 파트너 ID 목록을 조회한다.
        List<Long> partnerIds = partnerQuery.queryGetPartnersByUserId(user.getId()).stream().map(Partner::getId).toList();
        // 파트너 목록에 속한 상품 그룹 목록을 조회한다.
        Slice<ProductGroup> productGroups = productGroupQuery.queryGetProductGroupsSliceByPartnerIds(partnerIds, pageable);
        Slice<ProductGroupListGetResponseDto> productGroupDtos = ProductGroupListGetResponseDto.createAll(productGroups);

        return PageSliceResult.create(productGroupDtos);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductOptionGroupListGetResponseDto> getProductOptionGroupList(Long productGroupId) {
        // 상품 그룹을 조회한다.
        ProductGroup productGroup = productGroupQuery.queryGetProductGroupByProductGroupId(productGroupId);
        // 상품 그룹에 속한 옵션 그룹 목록을 조회한다.
        List<OptionGroup> optionGroups = optionGroupQuery.queryGetOptionGroupsByProductGroupId(productGroup.getId());

        return ProductOptionGroupListGetResponseDto.createAll(optionGroups);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductOptionGroupApplicationListGetResponseDto> getProductOptionGroupApplicationList(Long productGroupId) {
        // 상품 그룹을 조회한다.
        ProductGroup productGroup = productGroupQuery.queryGetProductGroupByProductGroupId(productGroupId);
        // 상품 그룹에 속한 상품 목록을 조회한다.
        List<Product> products = productQuery.queryGetProductsByProductGroupId(productGroup.getId());

        return ProductOptionGroupApplicationListGetResponseDto.createAll(products);
    }

    @Override
    @Transactional
    public ProductGroupPathGetResponseDto changeProductGroupState(Long productGroupId, ProductGroupStateChangeRequestDto productGroupStateDto) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByProductGroupId(productGroupId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMembership(user.getId());
        // 상품 그룹을 조회한다.
        ProductGroup productGroup = productGroupQuery.queryGetProductGroupByProductGroupId(productGroupId);
        // 상품 그룹 상태를 수정한다.
        productService.changeProductGroupState(productGroup, productGroupStateDto.stateType());

        return ProductGroupPathGetResponseDto.create(productGroup);
    }

    @Override
    @Transactional
    public ProductGroupPathGetResponseDto changeProductProgram(Long productGroupId, ProductProgramChangeRequestDto productProgramDto) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByProductGroupId(productGroupId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMembership(user.getId());
        // 상품 그룹을 조회한다.
        ProductGroup productGroup = productGroupQuery.queryGetProductGroupByProductGroupId(productGroupId);
        // 상품 그룹 프로그램을 수정한다.
        productService.changeProductGroup(productGroup, productFactory.toProductPlace(productProgramDto.toProductPlaceChangeDto()), productFactory.toProductProgram(productProgramDto.toProductProgramChangeDto()));

        return ProductGroupPathGetResponseDto.create(productGroup);
    }

    @Override
    @Transactional
    public ProductGroupPathGetResponseDto changeProductProgramDetail(Long productGroupId, ProductProgramDetailChangeRequestDto productProgramDetailDto) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByProductGroupId(productGroupId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMembership(user.getId());
        // 상품 그룹을 조회한다.
        ProductGroup productGroup = productGroupQuery.queryGetProductGroupByProductGroupId(productGroupId);
        // 상품 그룹 프로그램 상세를 수정한다.
        productService.changeProductGroup(productGroup, productFactory.toProductProgramDetail(productProgramDetailDto.toProductProgramDetailChangeDto()));

        return ProductGroupPathGetResponseDto.create(productGroup);
    }

    @Override
    @Transactional
    public ProductGroupPathGetResponseDto applyProductOptionGroup(Long productGroupId, Long productId, ProductOptionGroupChangeRequestDto productOptionGroupDto) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByProductGroupId(productGroupId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMembership(user.getId());
        // 상품 옵션 그룹을 적용한다.
        Product product = productOptionService.applyOptionGroup(productGroupId, productId, productOptionGroupDto.optionGroupId());

        return ProductGroupPathGetResponseDto.create(product);
    }

    @Override
    @Transactional
    public ProductGroupPathGetResponseDto applyCancelProductOptionGroup(Long productGroupId, Long productId, ProductOptionGroupChangeRequestDto productOptionGroupDto) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByProductGroupId(productGroupId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMembership(user.getId());
        // 상품 옵션 그룹을 적용 취소한다.
        Product product = productOptionService.applyCancelOptionGroup(productGroupId, productId, productOptionGroupDto.optionGroupId());

        return ProductGroupPathGetResponseDto.create(product);
    }

    @Override
    @Transactional
    public ProductGroupPathGetResponseDto deleteProductGroup(Long productGroupId) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByProductGroupId(productGroupId);
        // 파트너 회원(마스터) 권한을 확인한다.
        partner.validateIsPartnerUserMaster(user.getId());
        // 상품 그룹을 조회한다.
        ProductGroup productGroup = productGroupQuery.queryGetProductGroupByProductGroupId(productGroupId);
        // 상품 그룹을 삭제한다.
        productService.deleteProductGroup(productGroup);

        return ProductGroupPathGetResponseDto.create(productGroup);
    }

    @Override
    @Transactional
    public ProductGroupPathGetResponseDto deleteProduct(Long productGroupId, Long productId) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByProductGroupId(productGroupId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMembership(user.getId());
        // 상품 그룹을 조회한다.
        ProductGroup productGroup = productGroupQuery.queryGetProductGroupByProductGroupId(productGroupId);
        // 상품을 삭제한다.
        productService.deleteProduct(productGroupId, productId);

        return ProductGroupPathGetResponseDto.create(productGroup);
    }

    @Override
    @Transactional
    public ProductGroupPathGetResponseDto deleteOptionGroup(Long productGroupId, Long optionGroupId) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByProductGroupId(productGroupId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMembership(user.getId());
        // 상품 그룹을 조회한다.
        ProductGroup productGroup = productGroupQuery.queryGetProductGroupByProductGroupId(productGroupId);
        // 옵션 그룹을 삭제한다.
        optionService.deleteOptionGroup(productGroupId, optionGroupId);

        return ProductGroupPathGetResponseDto.create(productGroup);
    }
}