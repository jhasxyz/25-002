package app.orbit.api.domain.settlement.service;

public interface SettlementApiService {

    /**
     * 상품 그룹을 정산한다.
     */
    void settleProductGroup(
        Long productGroupId
    );
}