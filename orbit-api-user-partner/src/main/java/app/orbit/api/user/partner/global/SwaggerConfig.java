package app.orbit.api.user.partner.global;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import jakarta.servlet.ServletContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Slf4j
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI(ServletContext servletContext) {
        String contextPath = servletContext.getContextPath();
        Server server = new Server().url(contextPath);

        return new OpenAPI().servers(List.of(server)).components(this.getComponents()).info(this.getSwaggerInfo());
    }

    private Info getSwaggerInfo() {
        License license = new License();
        license.setUrl("");
        license.setName("");

        return new Info()
                .version("")
                .title("")
                .description("")
                .license(license);
    }

    private Components getComponents() {
        return new Components().addSecuritySchemes("access-token", this.createSecurityScheme());
    }

    private SecurityScheme createSecurityScheme() {
        return new SecurityScheme()
                .in(SecurityScheme.In.HEADER)
                .type(SecurityScheme.Type.HTTP)
                .name("Authorization")
                .scheme("bearer")
                .bearerFormat("JWT");
    }
}