package com.campus.ticket.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;

import com.campus.ticket.entity.User;

import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {

  // 根据用户名查询用户
  @Select("SELECT * FROM users WHERE username = #{username}")
  User findByUsername(@Param("username") String username);

  @Select("""
      SELECT r.role_name
      FROM roles r
      JOIN user_roles ur ON r.id = ur.role_id
      WHERE ur.user_id = #{userId}
      """)
  List<String> findRolesByUserId(@Param("userId") Long userId);

  // 新增用户
  @Insert("""
      INSERT INTO users
      (username, password, real_name, email, phone)
      VALUES
      (#{username}, #{password}, #{realName}, #{email}, #{phone})
      """)
  @Options(useGeneratedKeys = true, keyProperty = "id")
  int insert(User user);

  @Insert("""
      INSERT INTO user_roles (user_id, role_id)
      SELECT #{userId}, id
      FROM roles
      WHERE role_name = #{roleName}
      """)
  int assignRole(
      @Param("userId") Long userId,
      @Param("roleName") String roleName);
}
