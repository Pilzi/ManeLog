package com.lytanic.database.bean;

import org.jspecify.annotations.NullMarked;

@NullMarked
public record ProjectBean(String name,
                          String color,
                          Boolean archived,
                          Long focusDurationMin,
                          Long weeklyGoalMin) {
}
