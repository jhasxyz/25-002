package app.orbit.api.domain.settlement.service.logic;

import app.orbit.api.domain.mail.service.logic.MailServiceLogic;
import app.orbit.api.domain.settlement.service.SettlementApiService;
import app.orbit.core.domain.order.db.repository.OrderQuery;
import app.orbit.core.domain.product.db.entity.ProductGroup;
import app.orbit.core.domain.product.db.repository.ProductGroupQuery;
import app.orbit.core.domain.settlement.service.SettlementService;
import app.orbit.core.domain.settlement.service.handler.SettlementDocumentHandler;
import app.orbit.core.domain.settlement.db.repository.SettlementGroupQuery;
import app.orbit.core.domain.settlement.db.repository.SettlementQuery;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.repository.UserQuery;
import app.orbit.core.global.infrastructure.aws.ses.payload.MailType;
import app.orbit.core.global.infrastructure.aws.ses.payload.domain.SettlementMailDto;
import app.orbit.core.global.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class SettlementApiServiceLogic implements SettlementApiService {
    private final UserQuery userQuery;
    private final OrderQuery orderQuery;
    private final ProductGroupQuery productGroupQuery;
    private final SettlementQuery settlementQuery;
    private final SettlementGroupQuery settlementGroupQuery;
    private final SettlementService settlementService;
    private final SettlementDocumentHandler settlementDocumentHandler;
    private final MailServiceLogic mailServiceLogic;

    @Override
    @Transactional
    public void settleProductGroup(Long productGroupId) {
        // 로그인 회원을 조회한다.
        User user = userQuery.queryGetUserByUserId(SecurityUtils.getUserId());
        // 회원 권한을 검증한다.
        user.validateUserMaster();
        // 상품 그룹을 조회한다.
        ProductGroup productGroup = productGroupQuery.queryGetProductGroupByProductGroupId(productGroupId);

        this.createSettlements(productGroup);
        this.createSettlementGroup(productGroup);
        this.uploadSettlementDocumentFile(productGroup);
        this.uploadSettlementOrderDocumentFile(productGroup);
        this.sendSettlementMail(productGroup);
    }

    private void createSettlements(ProductGroup productGroup) {
        // 기존의 정산을 삭제한다.
        settlementQuery.queryDeleteSettlementByProductGroupId(productGroup.getId());
        // 정산을 생성한다.
        settlementService.createSettlement(productGroup);
    }

    private void createSettlementGroup(ProductGroup productGroup) {
        // 기존의 정산 그룹을 삭제한다.
        settlementGroupQuery.queryDeleteSettlementGroupByProductGroupId(productGroup.getId());
        // 정산 그룹을 생성한다.
        settlementService.createSettlementGroup(productGroup, orderQuery.queryGetOrdersByProductGroupId(productGroup.getId()));
    }

    private void uploadSettlementDocumentFile(ProductGroup productGroup) {
        // 정산 문서 파일을 업로드한다.
        settlementDocumentHandler.uploadSettlementDocumentFile(settlementGroupQuery.queryGetSettlementGroupByProductGroupId(productGroup.getId()));
    }

    private void uploadSettlementOrderDocumentFile(ProductGroup productGroup) {
        // 정산 주문 문서 파일을 업로드한다.
        settlementDocumentHandler.uploadSettlementOrderDocumentFile(productGroup, orderQuery.queryGetOrdersByProductGroupId(productGroup.getId()));
    }

    private void sendSettlementMail(ProductGroup productGroup) {
        // 파트너 회원에게 정산 메일을 발송한다.
        mailServiceLogic.send(MailType.SETTLEMENT_MAIL, SettlementMailDto.create(productGroup));
    }
}