package app.orbit.core;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
@ConfigurationPropertiesScan(value = {
    "app.orbit"
})
public class AppConfigPropertyScan {
    // ...
}