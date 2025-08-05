//package app.orbit.core.global.security;
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.cors.CorsConfiguration;
//import org.springframework.web.cors.CorsConfigurationSource;
//import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
//import java.util.List;
//
//@Slf4j
//@Configuration
//public class SecurityCorsConfig {
//
//    @Bean
//    public CorsConfigurationSource corsConfigurationSource() {
//        CorsConfiguration corsConfig = new CorsConfiguration();
//        corsConfig.setMaxAge(3600L);
//        corsConfig.setAllowCredentials(true);
//        corsConfig.setAllowedOriginPatterns(List.of("http://localhost:3000"));
//        corsConfig.setAllowedMethods(List.of("HEAD", "OPTIONS", "GET", "POST", "PUT", "DELETE"));
//        corsConfig.setAllowedHeaders(List.of("Authorization", "Content-Type", "Content-Length", "Cache-Control", "Set-Cookie"));
//        corsConfig.setExposedHeaders(List.of("Authorization", "Content-Type", "Content-Length", "Cache-Control", "Set-Cookie"));
//
//        UrlBasedCorsConfigurationSource corsConfigSource = new UrlBasedCorsConfigurationSource();
//        corsConfigSource.registerCorsConfiguration("/**", corsConfig);
//
//        return corsConfigSource;
//    }
//}