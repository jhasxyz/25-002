package app.orbit.core.domain.user.db.repository.query;

import app.orbit.core.domain.user.db.entity.User;
import app.orbit.core.domain.user.db.repository.querydsl.UserQuerydslRepository;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 회원 쿼리 인터페이스
 */
public interface UserQueryRepository extends JpaRepository<User, Long>, UserQuerydslRepository {
    // ...
}