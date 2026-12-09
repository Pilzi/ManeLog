package com.lytanic.service.service.impl;

import com.lytanic.database.domain.ManeLogUserEntity;
import com.lytanic.database.enums.ManeLogRole;
import com.lytanic.database.worker.ManeLogUserWorker;
import com.lytanic.service.service.ManeLogUserService;
import jakarta.transaction.Transactional;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@NullMarked
@Service
public class ManeLogUserServiceImpl implements ManeLogUserService {
    private final ManeLogUserWorker maneLogUserWorker;

    private final PasswordEncoder passwordEncoder;

    public ManeLogUserServiceImpl(ManeLogUserWorker maneLogUserWorker,
                                  PasswordEncoder passwordEncoder) {
        this.maneLogUserWorker = maneLogUserWorker;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void createAdminUserIfNotDbIsEmpty() {
        if (maneLogUserWorker.countAll() <= 0) {
            String encodedPassword = passwordEncoder.encode("admin");

            maneLogUserWorker.save(new ManeLogUserEntity("admin", encodedPassword, ManeLogRole.OWNER, true));
        }
    }
}
