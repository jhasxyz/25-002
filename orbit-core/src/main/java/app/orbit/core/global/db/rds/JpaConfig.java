package app.orbit.core.global.db.rds;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Slf4j
@Configuration
@EnableJpaAuditing
@EntityScan(
    basePackages = {"app.orbit.core.domain.*.db.entity"}
)
@EnableJpaRepositories(
    basePackages = {"app.orbit.core.domain.*.db.repository"},
    repositoryImplementationPostfix = "Logic"
)
public class JpaConfig {
    // ...
}