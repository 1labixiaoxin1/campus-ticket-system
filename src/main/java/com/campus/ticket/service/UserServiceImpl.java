package com.campus.ticket.service;

import com.campus.ticket.dto.RegisterDTO;
import com.campus.ticket.entity.User;
import com.campus.ticket.exception.UserAlreadyExistsException;
import com.campus.ticket.mapper.UserMapper;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {

  private final UserMapper userMapper;

  private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

  public UserServiceImpl(UserMapper userMapper) {
    this.userMapper = userMapper;
  }

  @Transactional
  @Override
  public void register(RegisterDTO registerDTO) {

    // 1. 检查用户名是否已经存在
    User existingUser = userMapper.findByUsername(registerDTO.getUsername());

    if (existingUser != null) {
      throw new UserAlreadyExistsException("用户名已经存在");
    }
    // 2. 创建用户对象
    User user = new User();

    user.setUsername(registerDTO.getUsername());

    // 3. 使用 BCrypt 加密密码
    user.setPassword(
        passwordEncoder.encode(registerDTO.getPassword()));

    user.setRealName(registerDTO.getRealName());
    user.setEmail(registerDTO.getEmail());
    user.setPhone(registerDTO.getPhone());

    // 4. 保存用户
    userMapper.insert(user);
    userMapper.assignRole(user.getId(), "STUDENT");
  }
}
