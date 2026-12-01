package com.lytanic.service.services.impl;

import com.lytanic.service.bean.LoginRequestBean;
import com.lytanic.service.services.AuthService;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    @Override
    public @NonNull String login(@NonNull LoginRequestBean loginRequest) {
        return "";
    }
}
