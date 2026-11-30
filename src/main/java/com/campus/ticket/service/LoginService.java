
package com.campus.ticket.service;

import com.campus.ticket.dto.LoginDTO;
import com.campus.ticket.dto.LoginResponseDTO;

public interface LoginService {

  LoginResponseDTO login(LoginDTO loginDTO);
}
