package app.orbit.core.domain.partner.db.repository.querydsl.logic;

import app.orbit.core.domain.partner.db.entity.Partner;
import app.orbit.core.domain.partner.db.entity.QPartner;
import app.orbit.core.domain.partner.db.entity.QPartnerUser;
import app.orbit.core.domain.partner.db.entity.type.PartnerUserStateType;
import app.orbit.core.domain.partner.db.repository.querydsl.PartnerQuerydslRepository;
import app.orbit.core.domain.product.db.entity.QProductGroup;
import app.orbit.core.domain.user.db.entity.QUser;
import app.orbit.core.global.db.rds.JpaUtils;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

/**
 * 파트너 쿼리 클래스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@SuppressWarnings(value = {"ALL"})
public class PartnerQuerydslRepositoryLogic implements PartnerQuerydslRepository {
    private final JPAQueryFactory queryFactory;
    private final QUser user = QUser.user;
    private final QPartner partner = QPartner.partner;
    private final QPartnerUser partnerUser = QPartnerUser.partnerUser;
    private final QProductGroup productGroup = QProductGroup.productGroup;

    @Override
    @Transactional(readOnly = true)
    public Optional<Partner> getPartnerByPartnerId(Long partnerId) {
        Partner queryResult = queryFactory.select(partner).from(partner)
                .where(partner.id.eq(partnerId))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Partner> getPartnerByProductGroupId(Long productGroupId) {
        Partner queryResult = queryFactory.select(partner).from(productGroup)
                .join(productGroup.partner, partner)
                .where(productGroup.id.eq(productGroupId))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }

    @Override
    @Transactional(readOnly = true)
    public Boolean getPartnerExistenceByPartnerProfileName(String partnerProfileName) {
        Integer queryResult = queryFactory.selectOne().from(partner)
                .where(partner.profile.name.eq(partnerProfileName))
                .fetchFirst();

        return queryResult != null;
    }

    @Override
    @Transactional(readOnly = true)
    public Boolean getPartnerExistenceByPartnerProfileEmail(String partnerProfileEmail) {
        Integer queryResult = queryFactory.selectOne().from(partner)
                .where(partner.profile.email.eq(partnerProfileEmail))
                .fetchFirst();

        return queryResult != null;
    }

    @Override
    @Transactional(readOnly = true)
    public Boolean getPartnerExistenceByPartnerProfilePhoneNumber(String partnerProfilePhoneNumber) {
        Integer queryResult = queryFactory.selectOne().from(partner)
                .where(partner.profile.phone.number.eq(partnerProfilePhoneNumber))
                .fetchFirst();

        return queryResult != null;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Partner> getPartnersByUserId(Long userId, PartnerUserStateType partnerUserStateType) {
        List<Partner> queryResults = queryFactory.select(partner).from(partner)
                .join(partner.partnerUsers, partnerUser)
                .where(partnerUser.user.id.eq(userId), partnerUser.stateType.eq(partnerUserStateType))
                .fetch();

        return queryResults;
    }

    @Override
    @Transactional(readOnly = true)
    public Slice<Partner> getPartnersPageSliceByUserId(Long userId, PartnerUserStateType partnerUserStateType, Pageable pageable) {
        List<Partner> queryResults = queryFactory.select(partner).from(partner)
                .join(partner.partnerUsers, partnerUser)
                .where(partnerUser.user.id.eq(userId), partnerUser.stateType.eq(partnerUserStateType))
                .orderBy(partner.id.desc())
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize() + 1)
                .fetch();

        return JpaUtils.toSlice(queryResults, pageable);
    }
}