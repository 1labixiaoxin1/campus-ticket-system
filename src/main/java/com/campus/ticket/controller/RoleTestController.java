
package com.campus.ticket.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/test")
public class RoleTestController {

  // 学生专属接口
  @GetMapping("/student")
  @PreAuthorize("hasRole('STUDENT')")
  public Map<String, String> student() {
    return Map.of("message", "学生权限验证成功");
  }

  // 管理员专属接口
  @GetMapping("/admin")
  @PreAuthorize("hasRole('ADMIN')")
  public Map<String, String> admin() {
    return Map.of("message", "管理员权限验证成功");
  }

  // 维修人员专属接口
  @GetMapping("/repairer")
  @PreAuthorize("hasRole('REPAIRER')")
  public Map<String, String> repairer() {
    return Map.of("message", "维修人员权限验证成功");
  }
}
