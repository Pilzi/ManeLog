package com.lytanic.database.domain;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import org.jspecify.annotations.NullMarked;

@Entity
@Table(name = "project")
@NullMarked
public class ProjectEntity {
    @Nullable
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @Column(name = "color", length = 10, nullable = false)
     private String color;

    @Column(name = "archived", nullable = false)
    private Boolean archived;

    @Column(name = "focus_duration_min")
    private Long focusDurationMin;

    @Column(name = "weekly_goal_min")
    private Long weeklyGoalMin;

    protected ProjectEntity() {}

    public ProjectEntity(String name,
                         String color,
                         Boolean archived,
                         Long focusDurationMin,
                         Long weeklyGoalMin) {
        this.name = name;
        this.color = color;
        this.archived = archived;
        this.focusDurationMin = focusDurationMin;
        this.weeklyGoalMin = weeklyGoalMin;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Boolean getArchived() {
        return archived;
    }

    public void setArchived(Boolean archived) {
        this.archived = archived;
    }

    public Long getFocusDurationMin() {
        return focusDurationMin;
    }

    public void setFocusDurationMin(Long focusDurationMin) {
        this.focusDurationMin = focusDurationMin;
    }

    public Long getWeeklyGoalMin() {
        return weeklyGoalMin;
    }

    public void setWeeklyGoalMin(Long weeklyGoalMin) {
        this.weeklyGoalMin = weeklyGoalMin;
    }
}
