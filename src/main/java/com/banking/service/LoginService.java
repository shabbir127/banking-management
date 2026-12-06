package com.banking.service;

import com.banking.dto.LoginRequestDTO;
import com.banking.dto.LoginResponseDTO;

public interface LoginService {

    LoginResponseDTO login(LoginRequestDTO request);
}
