package com.prime.service;

import com.prime.dto.LoginRequestDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface LoginService {
    ResponseEntity<?> login(LoginRequestDto login);
}
