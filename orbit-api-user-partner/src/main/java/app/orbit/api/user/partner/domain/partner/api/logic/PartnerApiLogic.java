package app.orbit.api.user.partner.domain.partner.api.logic;

import app.orbit.api.user.partner.domain.partner.api.PartnerApi;
import app.orbit.api.user.partner.domain.partner.payload.request.*;
import app.orbit.api.user.partner.domain.partner.payload.response.*;
import app.orbit.api.user.partner.domain.partner.service.PartnerApiService;
import app.orbit.core.global.api.ServerResult;
import app.orbit.core.global.dto.page.PageResult;
import app.orbit.core.global.dto.page.PageSliceResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = {"/api"})
public class PartnerApiLogic implements PartnerApi {
    private final PartnerApiService partnerApiService;

    @Override
    @PostMapping(value = {"/partners"})
    public ResponseEntity<ServerResult<PartnerPathGetResponseDto>> createPartner(
        @RequestBody(required = true) PartnerCreateRequestDto partnerDto
    ) {
        ServerResult<PartnerPathGetResponseDto> result = ServerResult.ok(partnerApiService.createPartner(partnerDto));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @PostMapping(value = {"/partner-users"})
    public ResponseEntity<ServerResult<PartnerPathGetResponseDto>> createPartnerUser(
        @PathVariable(required = true) Long partnerId,
        @RequestBody(required = true) PartnerUserCreateRequestDto partnerUserDto
    ) {
        ServerResult<PartnerPathGetResponseDto> result = ServerResult.ok(partnerApiService.createPartnerUser(partnerId, partnerUserDto));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/partners/{partnerId}"})
    public ResponseEntity<ServerResult<PartnerGetResponseDto>> getPartner(
        @PathVariable(required = true) Long partnerId
    ) {
        ServerResult<PartnerGetResponseDto> result = ServerResult.ok(partnerApiService.getPartner(partnerId));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/partners"})
    public ResponseEntity<ServerResult<PageSliceResult<PartnerListGetResponseDto>>> getPartnerList(
        @RequestParam(required = true) Integer page,
        @RequestParam(required = true) Integer pageSize
    ) {
        ServerResult<PageSliceResult<PartnerListGetResponseDto>> result = ServerResult.ok(partnerApiService.getPartnerList(PageRequest.of(page, pageSize)));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/partner-users"})
    public ResponseEntity<ServerResult<PartnerUserGetResponseDto>> getPartnerUser(
        @RequestParam(required = true) Long partnerId,
        @RequestParam(required = true) String userEmail
    ) {
        ServerResult<PartnerUserGetResponseDto> result = ServerResult.ok(partnerApiService.getPartnerUser(partnerId, userEmail));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @GetMapping(value = {"/partners/{partnerId}/product-groups"})
    public ResponseEntity<ServerResult<PageResult<PartnerProductGroupListGetResponseDto>>> getPartnerProductGroupList(
        @PathVariable(required = true) Long partnerId,
        @RequestParam(required = true) Integer page,
        @RequestParam(required = true) Integer pageSize
    ) {
        ServerResult<PageResult<PartnerProductGroupListGetResponseDto>> result = ServerResult.ok(partnerApiService.getPartnerProductGroupList(partnerId, PageRequest.of(page, pageSize)));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @PatchMapping(value = {"/partners/{partnerId}"})
    public ResponseEntity<ServerResult<PartnerPathGetResponseDto>> changePartner(
        @PathVariable(required = true) Long partnerId,
        @RequestBody(required = true) PartnerChangeRequestDto partnerDto
    ) {
        ServerResult<PartnerPathGetResponseDto> result = ServerResult.ok(partnerApiService.changePartner(partnerId, partnerDto));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @PatchMapping(value = {"/partner-users/role"})
    public ResponseEntity<ServerResult<PartnerPathGetResponseDto>> changePartnerUserRole(
        @RequestParam(required = true) Long partnerId,
        @RequestBody(required = true) PartnerUserRoleChangeRequestDto partnerUserRoleDto
    ) {
        ServerResult<PartnerPathGetResponseDto> result = ServerResult.ok(partnerApiService.changePartnerUserRole(partnerId, partnerUserRoleDto));

        return new ResponseEntity<>(result, result.status());
    }

    @Override
    @PatchMapping(value = {"/partner-users/state"})
    public ResponseEntity<ServerResult<PartnerPathGetResponseDto>> changePartnerUserState(
        @RequestParam(required = true) Long partnerId,
        @RequestBody(required = true) PartnerUserStateChangeRequestDto partnerUserStateDto
    ) {
        ServerResult<PartnerPathGetResponseDto> result = ServerResult.ok(partnerApiService.changePartnerUserState(partnerId, partnerUserStateDto));

        return new ResponseEntity<>(result, result.status());
    }
}