package com.lytanic.database.repository;

import com.lytanic.database.domain.ManeLogUserEntity;
import jakarta.annotation.Nonnull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ManeLogUserRepository extends JpaRepository<ManeLogUserEntity, Long> {
    @Nonnull
    List<ManeLogUserEntity> email(@Nonnull String email);

    @Nonnull
    Optional<ManeLogUserEntity> findManelogUserEntityByEmail(@Nonnull String email);

    boolean existsManeLogUserEntitiesByEmail(String email);
}
