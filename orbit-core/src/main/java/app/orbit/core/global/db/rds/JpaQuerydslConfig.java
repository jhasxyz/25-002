package app.orbit.core.global.db.rds;

import com.querydsl.jpa.DefaultQueryHandler;
import com.querydsl.jpa.Hibernate5Templates;
import com.querydsl.jpa.QueryHandler;
import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class JpaQuerydslConfig {

    @PersistenceContext
    private EntityManager entityManager;

    @Bean
    public JPAQueryFactory jpaQueryFactory() {
        // return new JPAQueryFactory(JPQLTemplates.DEFAULT, entityManager);
        return new JPAQueryFactory(new JpaCustomHibernate5Templates(), entityManager);
    }

    public static class JpaCustomHibernate5Templates extends Hibernate5Templates {

        @Override
        public QueryHandler getQueryHandler() {
            return DefaultQueryHandler.DEFAULT;
        }
    }
}