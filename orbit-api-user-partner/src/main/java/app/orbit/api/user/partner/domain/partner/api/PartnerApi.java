package app.orbit.api.user.partner.domain.partner.api;

import app.orbit.api.user.partner.domain.partner.payload.request.*;
import app.orbit.api.user.partner.domain.partner.payload.response.*;
import app.orbit.core.global.api.ServerResult;
import app.orbit.core.global.dto.page.PageResult;
import app.orbit.core.global.dto.page.PageSliceResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Partner", description = "파트너 APIs")
@SecurityRequirement(name = "access-token")
public interface PartnerApi {

    /**
     * 파트너를 생성한다.
     * - 로그인 회원이 파트너 관리자가 된다.
     */
    @Operation(summary = "파트너 생성", description = "")
    ResponseEntity<ServerResult<PartnerPathGetResponseDto>> createPartner(
        PartnerCreateRequestDto partnerDto
    );

    /**
     * 파트너 회원을 생성한다.
     * - 파트너 회원을 초대한다.
     */
    @Operation(summary = "파트너 회원 생성", description = "")
    ResponseEntity<ServerResult<PartnerPathGetResponseDto>> createPartnerUser(
        Long partnerId,
        PartnerUserCreateRequestDto partnerUserDto
    );

    /**
     * 파트너를 조회한다.
     */
    @Operation(summary = "파트너 조회", description = "")
    ResponseEntity<ServerResult<PartnerGetResponseDto>> getPartner(
        Long partnerId
    );

    /**
     * 파트너 목록을 조회한다.
     * - 로그인 회원이 속한 파트너 목록을 조회한다.
     */
    @Operation(summary = "파트너 목록 조회", description = "")
    ResponseEntity<ServerResult<PageSliceResult<PartnerListGetResponseDto>>> getPartnerList(
        Integer page,
        Integer pageSize
    );

    /**
     * 파트너 회원을 조회한다.
     */
    @Operation(summary = "파트너 회원 조회", description = "")
    ResponseEntity<ServerResult<PartnerUserGetResponseDto>> getPartnerUser(
        Long partnerId,
        String userEmail
    );

    /**
     * 파트너 상품 그룹 목록을 조회한다.
     */
    @Operation(summary = "파트너 상품 그룹 목록 조회", description = "")
    ResponseEntity<ServerResult<PageResult<PartnerProductGroupListGetResponseDto>>> getPartnerProductGroupList(
        Long partnerId,
        Integer page,
        Integer pageSize
    );

    /**
     * 파트너를 수정한다.
     */
    @Operation(summary = "파트너 수정", description = "")
    ResponseEntity<ServerResult<PartnerPathGetResponseDto>> changePartner(
        Long partnerId,
        PartnerChangeRequestDto partnerDto
    );

    /**
     * 파트너 회원 권한을 수정한다.
     */
    @Operation(summary = "파트너 회원 권한 수정", description = "")
    ResponseEntity<ServerResult<PartnerPathGetResponseDto>> changePartnerUserRole(
        Long partnerId,
        PartnerUserRoleChangeRequestDto partnerUserRoleDto
    );

    /**
     * 파트너 회원 상태를 수정한다.
     * - 해당 파트너의 회원으로 가입 승인한다.
     * - 해당 파트너의 회원으로 가입 취소한다.
     */
    @Operation(summary = "파트너 회원 상태 수정", description = "")
    ResponseEntity<ServerResult<PartnerPathGetResponseDto>> changePartnerUserState(
        Long partnerId,
        PartnerUserStateChangeRequestDto partnerUserStateDto
    );
}