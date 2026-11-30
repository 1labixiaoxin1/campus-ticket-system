
package com.campus.ticket.service;

import com.campus.ticket.config.JwtProperties;
import com.campus.ticket.dto.LoginDTO;
import com.campus.ticket.dto.LoginResponseDTO;
import com.campus.ticket.entity.User;
import com.campus.ticket.exception.InvalidCredentialsException;
import com.campus.ticket.mapper.UserMapper;
import com.campus.ticket.util.JwtUtil;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginServiceImpl implements LoginService {

  private final UserMapper userMapper;
  private final JwtUtil jwtUtil;
  private final JwtProperties jwtProperties;

  private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

  public LoginServiceImpl(
      UserMapper userMapper,
      JwtUtil jwtUtil,
      JwtProperties jwtProperties) {
    this.userMapper = userMapper;
    this.jwtUtil = jwtUtil;
    this.jwtProperties = jwtProperties;
  }

  @Override
  public LoginResponseDTO login(LoginDTO loginDTO) {

    // 1. 根据用户名查询用户
    User user = userMapper.findByUsername(loginDTO.getUsername());

    // 2. 检查用户是否存在，以及密码是否正确
    if (user == null ||
        !passwordEncoder.matches(
            loginDTO.getPassword(),
            user.getPassword())) {
      throw new InvalidCredentialsException("用户名或密码错误");
    }

    List<String> roles = userMapper.findRolesByUserId(user.getId());
    // 3. 生成 JWT Token
    String token = jwtUtil.generateToken(user.getUsername(), roles);
    // 4. 返回登录结果
    return new LoginResponseDTO(
        token,
        "Bearer",
        jwtProperties.getExpiration(),
        roles);
  }
}
