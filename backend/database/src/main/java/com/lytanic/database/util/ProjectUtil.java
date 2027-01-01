package com.lytanic.database.util;

import com.lytanic.database.bean.ProjectBean;
import com.lytanic.database.domain.ProjectEntity;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class ProjectUtil {
    public static ProjectBean entityToBean(ProjectEntity entity) {
        return new ProjectBean(
                entity.getName(),
                entity.getColor(),
                entity.getArchived(),
                entity.getFocusDurationMin(),
                entity.getWeeklyGoalMin()
        );
    }
}
