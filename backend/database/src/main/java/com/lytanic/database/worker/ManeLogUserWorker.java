package com.lytanic.database.worker;

import com.lytanic.database.domain.ManeLogUserEntity;
import com.lytanic.database.repository.ManeLogUserRepository;
import org.jspecify.annotations.NullMarked;
import org.springframework.stereotype.Component;

import java.util.Optional;

@NullMarked
@Component
public class ManeLogUserWorker {
    private final ManeLogUserRepository maneLogUserRepository;

    public ManeLogUserWorker(ManeLogUserRepository maneLogUserRepository) {
        this.maneLogUserRepository = maneLogUserRepository;
    }

    public Optional<ManeLogUserEntity> find(String email) {
        return maneLogUserRepository.findManelogUserEntityByEmail(email);
    }

    public Long countAll() {
        return maneLogUserRepository.count();
    }

    public void save(ManeLogUserEntity entity) {
        maneLogUserRepository.save(entity);
    }

    public boolean isPresent(String email) {
        return maneLogUserRepository.existsManeLogUserEntitiesByEmail(email);
    }
}
