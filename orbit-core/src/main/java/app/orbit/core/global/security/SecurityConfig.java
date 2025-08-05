//package app.orbit.core.global.security;
//
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.HttpMethod;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
//import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.crypto.factory.PasswordEncoderFactories;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.web.cors.CorsConfigurationSource;
//import org.springframework.web.cors.CorsUtils;
//
//@Slf4j
//@Configuration
//@EnableWebSecurity
//@EnableMethodSecurity
//@RequiredArgsConstructor
//public class SecurityConfig {
//    private final CorsConfigurationSource corsConfigurationSource;
//
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
//    }
//
//    @Bean
//    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfig) throws Exception {
//        return authenticationConfig.getAuthenticationManager();
//    }
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http.csrf(AbstractHttpConfigurer::disable);
//        http.formLogin(AbstractHttpConfigurer::disable);
//        http.cors(cors -> cors.configurationSource(corsConfigurationSource));
//
//        http.sessionManagement(e -> e
//                .sessionCreationPolicy(SessionCreationPolicy.STATELESS));
//        http.authorizeHttpRequests(e -> e
//                .requestMatchers(CorsUtils::isPreFlightRequest).permitAll()
//                // .requestMatchers("/api/**").permitAll()
//                .requestMatchers(HttpMethod.POST, "/api/users/login").permitAll() // [공통] 회원 로그인
//                .requestMatchers(HttpMethod.POST, "/orbit-user/api/users").permitAll() // [회원] 회원 가입
//                .requestMatchers(HttpMethod.POST, "/orbit-user-partner/api/users").permitAll() // [회원 파트너] 회원 가입
//
//                .requestMatchers(HttpMethod.GET, "/orbit-user/api/product-groups").permitAll() // [회원] 상품 그룹 목록 조회
//                .requestMatchers(HttpMethod.GET, "/orbit-user/api/product-groups/*").permitAll() // [회원] 상품 그룹 조회
//                .requestMatchers(HttpMethod.GET, "/orbit-user/api/product-groups/*/products").permitAll() // [회원] 상품 목록 조회
//                .requestMatchers(HttpMethod.GET, "/orbit-user/api/product-groups/*/products/*/options").permitAll() // [회원] 옵션 목록 조회
//
//                .requestMatchers("/api-docs/**", "/swagger-ui/**", "/swagger-ui.html", "/swagger-resources/**").permitAll()
//                .anyRequest().authenticated()
//        );
//
//        return http.build();
//    }
//}