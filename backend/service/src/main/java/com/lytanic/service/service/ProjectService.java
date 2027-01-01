package com.lytanic.service.service;

import com.lytanic.database.bean.ProjectBean;
import org.jspecify.annotations.NullMarked;
import org.springframework.stereotype.Service;

import java.util.List;

@NullMarked
public interface ProjectService {
    List<ProjectBean> getAll();
}
