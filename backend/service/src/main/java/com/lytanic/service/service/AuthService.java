package com.lytanic.service.service;

import com.lytanic.database.enums.ManeLogRole;
import com.lytanic.service.bean.LoginRequestBean;
import com.lytanic.service.bean.ResetPasswordRequestBean;
import org.jspecify.annotations.NullMarked;

@NullMarked
public interface AuthService {
    boolean login(LoginRequestBean loginRequest);

    void register(String email,
                  String secret,
                  ManeLogRole role,
                  boolean forceSecretChange);

    boolean passwordMatches(String plainPassword,
                            String databasePassword);

    Boolean onlyAdminAccountExists();

    void resetPassword(String email, ResetPasswordRequestBean req);
}
