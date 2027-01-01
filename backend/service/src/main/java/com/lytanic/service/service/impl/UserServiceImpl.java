package com.lytanic.service.service.impl;

import com.lytanic.database.bean.ManeLogUserBean;
import com.lytanic.database.domain.ManeLogUserEntity;
import com.lytanic.database.enums.ManeLogRole;
import com.lytanic.database.util.ManeLogUserUtil;
import com.lytanic.database.worker.ManeLogUserWorker;
import com.lytanic.service.service.UserService;
import jakarta.transaction.Transactional;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.authentication.password.CompromisedPasswordChecker;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@NullMarked
@Service
public class UserServiceImpl implements UserService {
    public static final String DEFAULT_USER_NAME = "admin";
    public static final String DEFAULT_USER_PASSWORD = "admin";
    private final ManeLogUserWorker maneLogUserWorker;

    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(ManeLogUserWorker maneLogUserWorker,
                           PasswordEncoder passwordEncoder) {
        this.maneLogUserWorker = maneLogUserWorker;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void createAdminUserIfNotDbIsEmpty() {
        if (maneLogUserWorker.countAll() <= 0) {
            String encodedPassword = passwordEncoder.encode(DEFAULT_USER_PASSWORD);

            maneLogUserWorker.save(new ManeLogUserEntity(DEFAULT_USER_NAME, encodedPassword, ManeLogRole.OWNER, true));
        }
    }

    @Override
    public List<ManeLogUserBean> getAll() {
        return maneLogUserWorker.getAll().stream().map(ManeLogUserUtil::entityToBean).toList();
    }
}
