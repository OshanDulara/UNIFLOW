// src/main/java/com/example/cms/service/impl/UserServiceImpl.java
package com.example.cms.service.impl;

import com.example.cms.service.AuthService;
import com.example.cms.web.dto.*;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements AuthService {
    @Override
    public UserDto register(RegisterRequest req) {
        // TODO: save user, assign role, hash password, return DTO
        return new UserDto(1L, req.getFirstName(), req.getLastName(), req.getEmail());
    }

    @Override
    public TokenResponse login(LoginRequest req) {
        // TODO: validate credentials, return real JWT
        return new TokenResponse("dummy-token");
    }
}
