package app.orbit.api.domain.settlement.api;

import app.orbit.core.global.api.ServerResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Settlement", description = "정산 APIs")
@SecurityRequirement(name = "access-token")
public interface SettlementApi {

    /**
     * 상품 그룹을 정산한다.
     */
    @Operation(summary = "상품 그룹 정산", description = "")
    ResponseEntity<ServerResult<Void>> settleProductGroup(
        Long productGroupId
    );
}