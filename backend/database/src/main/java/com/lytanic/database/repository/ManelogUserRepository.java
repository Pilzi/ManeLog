package com.lytanic.database.repository;

import com.lytanic.database.domain.ManelogUserEntity;
import jakarta.annotation.Nonnull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ManelogUserRepository extends JpaRepository<ManelogUserEntity, Long> {
    @Nonnull
    List<ManelogUserEntity> email(@Nonnull String email);

    @Nonnull
    Optional<ManelogUserEntity> findManelogUserEntityByEmail(@Nonnull String email);
}
