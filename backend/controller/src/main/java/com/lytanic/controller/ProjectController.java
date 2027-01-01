package com.lytanic.controller;

import com.lytanic.service.bean.project.ProjectDisplayResponse;
import com.lytanic.service.service.ProjectService;
import org.jspecify.annotations.NullMarked;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@NullMarked
@Controller
@RequestMapping(value = "/project")
public class ProjectController {
    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public ResponseEntity<ProjectDisplayResponse> getProjects() {
        return ResponseEntity.ok(new ProjectDisplayResponse(projectService.getAll()));
    }
}
