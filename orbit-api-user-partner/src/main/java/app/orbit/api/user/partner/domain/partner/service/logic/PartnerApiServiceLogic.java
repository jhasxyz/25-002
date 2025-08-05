package app.orbit.api.user.partner.domain.partner.service.logic;

import app.orbit.api.user.partner.domain.partner.payload.request.*;
import app.orbit.api.user.partner.domain.partner.payload.response.*;
import app.orbit.api.user.partner.domain.partner.service.PartnerApiService;
import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.partner.db.entity.PartnerUser;
import app.orbit.core.domain.partner.db.factory.PartnerFactory;
import app.orbit.core.domain.partner.service.PartnerService;
import app.orbit.core.domain.partner.service.PartnerUserService;
import app.orbit.core.domain.partner.db.repository.PartnerQuery;
import app.orbit.core.domain.partner.db.repository.PartnerUserQuery;
import app.orbit.core.domain.product.db.repository.ProductGroupQuery;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.repository.UserQuery;
import app.orbit.core.global.dto.page.PageResult;
import app.orbit.core.global.dto.page.PageSliceResult;
import app.orbit.core.global.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class PartnerApiServiceLogic implements PartnerApiService {
    private final UserQuery userQuery;
    private final PartnerQuery partnerQuery;
    private final PartnerUserQuery partnerUserQuery;
    private final ProductGroupQuery productGroupQuery;
    private final PartnerService partnerService;
    private final PartnerUserService partnerUserService;
    private final PartnerFactory partnerFactory;

    @Override
    @Transactional
    public PartnerPathGetResponseDto createPartner(PartnerCreateRequestDto partnerDto) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 생성한다.
        Partner partner = partnerService.createPartner(partnerFactory.toPartner(user, partnerDto.toPartnerCreateDto()));
        // 파트너 회원을 생성한다.
        partnerUserService.createPartnerUser(partner, partnerFactory.toPartnerUser(user, partner, partnerDto.toPartnerUserCreateDto()));

        return PartnerPathGetResponseDto.create(partner);
    }

    @Override
    @Transactional
    public PartnerPathGetResponseDto createPartnerUser(Long partnerId, PartnerUserCreateRequestDto partnerUserDto) {
        // 회원을 조회한다.
        User user = userQuery.queryGetUserByUserProfileEmail(partnerUserDto.userProfileEmail());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByPartnerId(partnerId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMaster(SecurityUtils.getUserId());
        // 파트너 회원을 생성한다.
        partnerUserService.createPartnerUser(partner, partnerFactory.toPartnerUser(user, partner, partnerUserDto.toPartnerUserCreateDto()));

        return PartnerPathGetResponseDto.create(partner);
    }

    @Override
    @Transactional(readOnly = true)
    public PartnerGetResponseDto getPartner(Long partnerId) {
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByPartnerId(partnerId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMembership(SecurityUtils.getUserId());

        return PartnerGetResponseDto.create(partner);
    }

    @Override
    @Transactional(readOnly = true)
    public PageSliceResult<PartnerListGetResponseDto> getPartnerList(Pageable pageable) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 로그인 회원이 속한 파트너 목록을 조회한다.
        Slice<PartnerListGetResponseDto> partnerListDtos = partnerQuery.queryGetPartnerPageSliceByUserId(user.getId(), pageable).map(partner -> PartnerListGetResponseDto.create(user, partner));

        return PageSliceResult.create(partnerListDtos);
    }

    @Override
    @Transactional(readOnly = true)
    public PartnerUserGetResponseDto getPartnerUser(Long partnerId, String userEmail) {
        // 회원을 조회한다.
        User user = userQuery.queryGetUserByUserProfileEmail(userEmail);
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByPartnerId(partnerId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMembership(SecurityUtils.getUserId());
        // 회원이 파트너에 속하는지 검증한다.
        partner.validateHasPartnerUser(user.getId());

        return PartnerUserGetResponseDto.create(user);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResult<PartnerProductGroupListGetResponseDto> getPartnerProductGroupList(Long partnerId, Pageable pageable) {
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByPartnerId(partnerId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMembership(SecurityUtils.getUserId());
        // 파트너에 속한 상품 그룹 목록을 조회한다.
        Page<PartnerProductGroupListGetResponseDto> partnerProductGroupListDtos = productGroupQuery.queryGetProductGroupsPageByPartnerId(partnerId, pageable).map(PartnerProductGroupListGetResponseDto::create);

        return PageResult.create(partnerProductGroupListDtos);
    }

    @Override
    @Transactional
    public PartnerPathGetResponseDto changePartner(Long partnerId, PartnerChangeRequestDto partnerDto) {
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByPartnerId(partnerId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMaster(SecurityUtils.getUserId());
        // 파트너 프로필을 수정한다.
        partnerService.changePartnerProfile(partner, partnerDto.toPartnerProfile());

        return PartnerPathGetResponseDto.create(partner);
    }

    @Override
    @Transactional
    public PartnerPathGetResponseDto changePartnerUserRole(Long partnerId, PartnerUserRoleChangeRequestDto partnerUserRoleDto) {
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByPartnerId(partnerId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMaster(SecurityUtils.getUserId());
        // 파트너 회원 권한을 수정한다.
        partnerUserService.changePartnerUserRole(partnerUserRoleDto.userId(), partner, partnerUserRoleDto.roleType());

        return PartnerPathGetResponseDto.create(partner);
    }

    @Override
    @Transactional
    public PartnerPathGetResponseDto changePartnerUserState(Long partnerId, PartnerUserStateChangeRequestDto partnerUserStateDto) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 파트너를 조회한다.
        Partner partner = partnerQuery.queryGetPartnerByPartnerId(partnerId);
        // 로그인 회원의 파트너 회원 여부를 검증한다.
        partner.validateIsPartnerUserMaster(user.getId());
        // 파트너 회원을 조회한다.
        PartnerUser partnerUser = partnerUserQuery.queryGetPartnerUserByUserIdAndPartnerId(user.getId(), partner.getId());

        if (partnerUserStateDto.stateType().isSignUp()) {
            partnerUserService.changePartnerUserState(partnerUser, partnerUserStateDto.stateType());
        } else {
            partnerUserService.deletePartnerUser(partnerUser);
        }

        return PartnerPathGetResponseDto.create(partner);
    }
}