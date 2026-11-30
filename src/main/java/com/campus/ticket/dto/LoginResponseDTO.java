package com.campus.ticket.dto;

import java.util.List;

public class LoginResponseDTO {

  private String token;
  private String tokenType;
  private long expiresIn;
  private List<String> roles;

  public LoginResponseDTO(
      String token,
      String tokenType,
      long expiresIn,
      List<String> roles) {

    this.token = token;
    this.tokenType = tokenType;
    this.expiresIn = expiresIn;
    this.roles = roles;
  }

  public String getToken() {
    return token;
  }

  public String getTokenType() {
    return tokenType;
  }

  public long getExpiresIn() {
    return expiresIn;
  }

  public List<String> getRoles() {
    return roles;
  }
}