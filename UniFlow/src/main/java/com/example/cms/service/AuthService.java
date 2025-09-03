// src/main/java/com/example/cms/service/UserService.java
package com.example.cms.service;

import com.example.cms.web.dto.*;

public interface AuthService {
    UserDto register(RegisterRequest req);
    TokenResponse login(LoginRequest req);
}
