package com.lytanic.database.worker;

import com.lytanic.database.bean.ProjectBean;
import com.lytanic.database.repository.ProjectRepository;
import com.lytanic.database.util.ProjectUtil;
import org.jspecify.annotations.NullMarked;
import org.springframework.stereotype.Component;

import java.util.List;

@NullMarked
@Component
public class ProjectWorker {
    private final ProjectRepository projectRepository;

    public ProjectWorker(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public List<ProjectBean> getAll() {
        return projectRepository.findAllProjects().stream()
                .map(ProjectUtil::entityToBean)
                .toList();
    }
}
