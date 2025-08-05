package app.orbit.api.user.partner.domain.partner.service;

import app.orbit.api.user.partner.domain.partner.payload.request.*;
import app.orbit.api.user.partner.domain.partner.payload.response.*;
import app.orbit.core.global.dto.page.PageResult;
import app.orbit.core.global.dto.page.PageSliceResult;
import org.springframework.data.domain.Pageable;

public interface PartnerApiService {

    /**
     * 파트너를 생성한다.
     * - 로그인 회원이 파트너 관리자가 된다.
     */
    PartnerPathGetResponseDto createPartner(
        PartnerCreateRequestDto partnerDto
    );

    /**
     * 파트너 회원을 생성한다.
     * - 파트너 회원을 초대한다.
     */
    PartnerPathGetResponseDto createPartnerUser(
        Long partnerId,
        PartnerUserCreateRequestDto partnerUserDto
    );

    /**
     * 파트너를 조회한다.
     */
    PartnerGetResponseDto getPartner(
        Long partnerId
    );

    /**
     * 파트너 목록을 조회한다.
     * - 로그인 회원이 속한 파트너 목록을 조회한다.
     */
    PageSliceResult<PartnerListGetResponseDto> getPartnerList(
        Pageable pageable
    );

    /**
     * 파트너 회원을 조회한다.
     */
    PartnerUserGetResponseDto getPartnerUser(
        Long partnerId,
        String userEmail
    );

    /**
     * 파트너 상품 그룹 목록을 조회한다.
     */
    PageResult<PartnerProductGroupListGetResponseDto> getPartnerProductGroupList(
        Long partnerId,
        Pageable pageable
    );

    /**
     * 파트너를 수정한다.
     */
    PartnerPathGetResponseDto changePartner(
        Long partnerId,
        PartnerChangeRequestDto partnerDto
    );

    /**
     * 파트너 회원 권한을 수정한다.
     */
    PartnerPathGetResponseDto changePartnerUserRole(
        Long partnerId,
        PartnerUserRoleChangeRequestDto partnerUserRoleDto
    );

    /**
     * 파트너 회원 상태를 수정한다.
     * - 해당 파트너의 회원으로 가입 승인한다.
     * - 해당 파트너의 회원으로 가입 취소한다.
     */
    PartnerPathGetResponseDto changePartnerUserState(
        Long partnerId,
        PartnerUserStateChangeRequestDto partnerUserStateDto
    );
}