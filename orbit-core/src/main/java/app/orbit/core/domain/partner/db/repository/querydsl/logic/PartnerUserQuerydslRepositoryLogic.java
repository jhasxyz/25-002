package app.orbit.core.domain.partner.db.repository.querydsl.logic;

import app.orbit.core.domain.partner.db.entity.PartnerUser;
import app.orbit.core.domain.partner.db.entity.QPartnerUser;
import app.orbit.core.domain.partner.db.repository.querydsl.PartnerUserQuerydslRepository;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

/**
 * 파트너 회원 쿼리 클래스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@SuppressWarnings(value = {"ALL"})
public class PartnerUserQuerydslRepositoryLogic implements PartnerUserQuerydslRepository {
    private final JPAQueryFactory queryFactory;
    private final QPartnerUser partnerUser = QPartnerUser.partnerUser;

    @Override
    @Transactional(readOnly = true)
    public Optional<PartnerUser> getPartnerUserByUserIdAndPartnerId(Long userId, Long partnerId) {
        PartnerUser partnerUser = queryFactory.select(this.partnerUser).from(this.partnerUser)
                .where(this.partnerUser.user.id.eq(userId), this.partnerUser.partner.id.eq(partnerId))
                .fetchOne();

        return Optional.ofNullable(partnerUser);
    }
}