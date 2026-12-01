package com.lytanic.database.repository;

import com.lytanic.database.domain.ManelogUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ManelogUserRepository extends JpaRepository<ManelogUserEntity, Long> {}
