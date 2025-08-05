package app.orbit.api.domain.settlement.api.logic;

import app.orbit.api.domain.settlement.api.SettlementApi;
import app.orbit.api.domain.settlement.service.SettlementApiService;
import app.orbit.core.global.api.ServerResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = {"/api"})
public class SettlementApiLogic implements SettlementApi {
    private final SettlementApiService settlementApiService;

    @Override
    @GetMapping(value = {"/settlements/{productGroupId}"})
    public ResponseEntity<ServerResult<Void>> settleProductGroup(
        @RequestParam(required = true) Long productGroupId
    ) {
        settlementApiService.settleProductGroup(productGroupId);

        ServerResult<Void> result = ServerResult.ok();

        return new ResponseEntity<>(result, result.status());
    }
}