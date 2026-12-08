package com.lytanic.service.services;

import com.lytanic.service.bean.LoginRequestBean;
import org.jspecify.annotations.NonNull;

public interface AuthService {
    boolean login(@NonNull LoginRequestBean loginRequest);

    boolean passwordMatches(@NonNull String plainPassword,
                            @NonNull String databasePassword);
}
