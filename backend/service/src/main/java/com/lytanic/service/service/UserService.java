package com.lytanic.service.service;

import com.lytanic.database.bean.ManeLogUserBean;
import org.jspecify.annotations.NullMarked;

import java.util.List;

@NullMarked
public interface UserService {
    void createAdminUserIfNotDbIsEmpty();

    List<ManeLogUserBean> getAll();
}
