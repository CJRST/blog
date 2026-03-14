package com.cjr.blog.service;

import com.cjr.blog.dto.request.LoginRequest;
import com.cjr.blog.dto.response.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest request);
}
