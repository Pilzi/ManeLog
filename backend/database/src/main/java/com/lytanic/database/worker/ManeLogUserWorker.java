package com.lytanic.database.worker;

import com.lytanic.database.domain.ManeLogUserEntity;
import com.lytanic.database.repository.ManeLogUserRepository;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;
import org.springframework.stereotype.Component;

import java.util.List;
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

    public String findSecret(String email) {
        return maneLogUserRepository.findManelogUserEntityByEmail(email).orElseThrow().getSecret();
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

    public void setSecret(String email, String encodedSecret) {
        ManeLogUserEntity entity = find(email).orElseThrow();
        entity.setSecret(encodedSecret);
        entity.setForceSecretChange(false);
    }

    public List<ManeLogUserEntity> getAll() {
        return maneLogUserRepository.findAll();
    }
}
