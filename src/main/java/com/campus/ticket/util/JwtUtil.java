
package com.campus.ticket.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;

@Component
public class JwtUtil {

  private final SecretKey key;
  private final long expiration;

  public JwtUtil(
      @Value("${jwt.secret}") String secret,
      @Value("${jwt.expiration}") long expiration) {

    this.key = Keys.hmacShaKeyFor(
        Decoders.BASE64.decode(secret));

    this.expiration = expiration;
  }

  // 生成包含用户角色的 JWT Token
  public String generateToken(String username, List<String> roles) {

    Date now = new Date();
    Date expireDate = new Date(
        now.getTime() + expiration);

    return Jwts.builder()
        .subject(username)
        .claim("roles", roles)
        .issuedAt(now)
        .expiration(expireDate)
        .signWith(key)
        .compact();
  }

  // 解析 Token，获取用户名
  public String getUsernameFromToken(String token) {

    Claims claims = Jwts.parser()
        .verifyWith(key)
        .build()
        .parseSignedClaims(token)
        .getPayload();

    return claims.getSubject();
  }

  // 从 JWT Token 中获取用户角色
  public List<String> getRolesFromToken(String token) {

    Claims claims = Jwts.parser()
        .verifyWith(key)
        .build()
        .parseSignedClaims(token)
        .getPayload();

    Object rolesClaim = claims.get("roles");

    if (!(rolesClaim instanceof List<?> roleList)) {
      return List.of();
    }

    return roleList.stream()
        .filter(String.class::isInstance)
        .map(String.class::cast)
        .toList();
  }

  // 验证 Token 是否有效
  public boolean isTokenValid(String token) {
    try {
      getUsernameFromToken(token);
      return true;
    } catch (Exception e) {
      return false;
    }
  }
}
