
package com.campus.ticket.controller;

import com.campus.ticket.dto.LoginDTO;
import com.campus.ticket.dto.LoginResponseDTO;
import com.campus.ticket.service.LoginService;

import jakarta.validation.Valid;

import java.util.Map;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class LoginController {

  private final LoginService loginService;

  public LoginController(LoginService loginService) {
    this.loginService = loginService;
  }

  // 用户登录
  @PostMapping("/login")
  public LoginResponseDTO login(
      @Valid @RequestBody LoginDTO loginDTO) {

    return loginService.login(loginDTO);
  }

  @GetMapping("/me")
  public Map<String, Object> getCurrentUser(
      org.springframework.security.core.Authentication authentication) {

    return Map.of(
        "message", "身份认证成功",
        "username", authentication.getName());
  }
}
