package com.quizapp.api_gateway.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.config.conditional.ConditionalOnEnabledFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtGrantedAuthoritiesConverterAdapter;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.web.server.util.matcher.ServerWebExchangeMatchers;

@EnableWebFluxSecurity
@Slf4j
@Configuration
public class SecurityConfig {

  @Bean
  @Order(1)
  public SecurityWebFilterChain publicChain(ServerHttpSecurity http) {
    log.info("Public Security Web Filter Chain");

    return http
            .securityMatcher(
                    ServerWebExchangeMatchers.pathMatchers("/access/**", "/actuator/**")
            )
            .csrf(ServerHttpSecurity.CsrfSpec::disable)
            .authorizeExchange(auth -> auth.anyExchange().permitAll())
            .build();
  }

  @Bean
  @Order(2)
  public SecurityWebFilterChain securedChain(ServerHttpSecurity http) {
    log.info("Secured Security Web Filter Chain");

    JwtGrantedAuthoritiesConverter authoritiesConverter =
            new JwtGrantedAuthoritiesConverter();
//    authoritiesConverter.setAuthoritiesClaimName("roles");
//    authoritiesConverter.setAuthorityPrefix("ROLE_");

    ReactiveJwtAuthenticationConverter jwtConverter =
            new ReactiveJwtAuthenticationConverter();
    jwtConverter.setJwtGrantedAuthoritiesConverter(
            new ReactiveJwtGrantedAuthoritiesConverterAdapter(authoritiesConverter)
    );

    return http
            .securityMatcher(ServerWebExchangeMatchers.anyExchange())
            .csrf(ServerHttpSecurity.CsrfSpec::disable)
            .authorizeExchange(auth -> auth
                    .pathMatchers("/quiz-service/**", "/question-service/**")
                    .authenticated()
            )
            .oauth2ResourceServer(oauth ->
                    oauth.jwt(jwt -> jwt.jwtAuthenticationConverter(jwtConverter))
            )
            .build();
  }
}

