package com.lytanic.service.services;

import com.lytanic.service.bean.LoginRequestBean;
import org.jspecify.annotations.NonNull;

public interface AuthService {
    @NonNull
    String /* jwt token */ login(@NonNull LoginRequestBean loginRequest);
}
