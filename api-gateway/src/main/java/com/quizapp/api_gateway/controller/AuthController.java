package com.quizapp.api_gateway.controller;

import com.quizapp.api_gateway.dto.LoginRequest;
import com.quizapp.api_gateway.utils.JwtOps;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/access")
public class AuthController {

  private final JwtOps jwtOps;

  public AuthController(JwtOps jwtOps) {
    this.jwtOps = jwtOps;
  }

  @PostMapping("/generateToken")
  public ResponseEntity<Map<String, String>> generateToken(@RequestBody LoginRequest request) {
    log.info("Login request: {}", request);
    if ("admin".equals(request.getUsername()) && "password".equals(request.getPassword())) {
      String token = jwtOps.generateToken(request.getUsername(), request.getPassword());
      return ResponseEntity.ok(Map.of("token", token));
    }
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "Invalid username or password"));
  }
}
