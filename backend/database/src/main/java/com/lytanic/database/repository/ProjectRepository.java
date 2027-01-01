package com.lytanic.database.repository;

import com.lytanic.database.domain.ProjectEntity;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@NullMarked
@Repository
public interface ProjectRepository extends JpaRepository<ProjectEntity, Long> {
    @Query("SELECT project" +
            " FROM ProjectEntity project")
    List<ProjectEntity> findAllProjects();
}
