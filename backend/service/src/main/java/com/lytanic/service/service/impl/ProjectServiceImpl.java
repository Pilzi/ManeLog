package com.lytanic.service.service.impl;

import com.lytanic.database.bean.ProjectBean;
import com.lytanic.database.worker.ProjectWorker;
import com.lytanic.service.service.ProjectService;
import jakarta.transaction.Transactional;
import org.jspecify.annotations.NullMarked;
import org.springframework.stereotype.Service;

import java.util.List;

@NullMarked
@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectWorker projectWorker;

    public ProjectServiceImpl(ProjectWorker projectWorker) {
        this.projectWorker = projectWorker;
    }

    @Override
    @Transactional
    public List<ProjectBean> getAll() {
        return projectWorker.getAll();
    }
}
