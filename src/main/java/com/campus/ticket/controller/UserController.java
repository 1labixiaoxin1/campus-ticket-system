
package com.campus.ticket.controller;

import com.campus.ticket.dto.RegisterDTO;
import com.campus.ticket.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @PostMapping("/register")
  @ResponseStatus(HttpStatus.CREATED)
  public Map<String, String> register(
      @Valid @RequestBody RegisterDTO registerDTO) {

    userService.register(registerDTO);

    return Map.of("message", "注册成功");
  }
}
