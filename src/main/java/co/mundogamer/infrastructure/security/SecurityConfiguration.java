package co.mundogamer.infrastructure.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration(proxyBeanMethods = false)
public class SecurityConfiguration {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(authorize -> authorize
                .requestMatchers(HttpMethod.GET, "/api/v1/health").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/v1/games", "/api/v1/games/{slug}").permitAll()
                .requestMatchers(HttpMethod.GET, "/", "/juegos", "/juegos/{slug}", "/css/catalog.css").permitAll()
                .requestMatchers(HttpMethod.GET, "/js/fusion-2048.mjs").permitAll()
                .anyRequest().denyAll())
                .build();
    }
}
