package com.lytanic.database.worker;

import com.lytanic.database.domain.ManelogUserEntity;
import com.lytanic.database.repository.ManelogUserRepository;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ManelogUserWorker {
    @Nonnull
    private final ManelogUserRepository manelogUserRepository;

    public ManelogUserWorker(@Nonnull ManelogUserRepository manelogUserRepository) {
        this.manelogUserRepository = manelogUserRepository;
    }

    @Nonnull
    public Optional<ManelogUserEntity> find(@Nonnull String email) {
        return manelogUserRepository.findManelogUserEntityByEmail(email);
    }
}
