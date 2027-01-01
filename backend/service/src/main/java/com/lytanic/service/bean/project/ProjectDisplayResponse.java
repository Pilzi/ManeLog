package com.lytanic.service.bean.project;

import com.lytanic.database.bean.ProjectBean;
import org.jspecify.annotations.NonNull;

import java.util.List;

public record ProjectDisplayResponse(@NonNull List<ProjectBean> projects) {
}
