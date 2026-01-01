package com.quizapp.api_gateway.config;

import javax.crypto.spec.SecretKeySpec;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;

@Configuration
public class JwtConfig {

  @Bean
  public ReactiveJwtDecoder jwtDecoder(JwtProperties jwtProperties) {
    return NimbusReactiveJwtDecoder.withSecretKey(
            new SecretKeySpec(jwtProperties.getSecret().getBytes(), "HmacSHA256"))
        .build();
  }
}
