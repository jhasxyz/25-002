package app.orbit.core.domain.user.db.repository.querydsl.logic;

import app.orbit.core.domain.user.db.entity.QUser;
import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.repository.querydsl.UserQuerydslRepository;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

/**
 * 회원 쿼리 클래스
 */
@Slf4j
@Repository
@RequiredArgsConstructor
@SuppressWarnings(value = {"ALL"})
public class UserQuerydslRepositoryLogic implements UserQuerydslRepository {
    private final JPAQueryFactory queryFactory;
    private final QUser user = QUser.user;

    @Override
    @Transactional(readOnly = true)
    public Boolean getUserExistenceByUserName(String userName) {
        Integer queryResult = queryFactory.selectOne().from(user)
                .where(user.name.eq(userName))
                .fetchFirst();

        return queryResult != null;
    }

    @Override
    @Transactional(readOnly = true)
    public Boolean getUserExistenceByUserProfileEmail(String userProfileEmail) {
        Integer queryResult = queryFactory.selectOne().from(user)
                .where(user.profile.email.eq(userProfileEmail))
                .fetchFirst();

        return queryResult != null;
    }

    @Override
    @Transactional(readOnly = true)
    public Boolean getUserExistenceByUserProfilePhoneNumber(String userProfilePhoneNumber) {
        Integer queryResult = queryFactory.selectOne().from(user)
                .where(user.profile.phone.number.eq(userProfilePhoneNumber))
                .fetchFirst();

        return queryResult != null;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> getUserByUserId(Long userId) {
        User queryResult = queryFactory.select(user).from(user)
                .where(user.id.eq(userId))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> getUserByUserName(String userName) {
        User queryResult = queryFactory.select(user).from(user)
                .where(user.name.eq(userName))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> getUserByUserProfileEmail(String userProfileEmail) {
        User queryResult = queryFactory.select(user).from(user)
                .where(user.profile.email.eq(userProfileEmail))
                .fetchOne();

        return Optional.ofNullable(queryResult);
    }
}