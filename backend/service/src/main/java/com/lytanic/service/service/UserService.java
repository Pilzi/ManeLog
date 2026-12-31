package com.lytanic.service.service;

import com.lytanic.database.bean.ManeLogUserBean;
import org.jspecify.annotations.NonNull;

import java.util.List;

public interface UserService {
    void createAdminUserIfNotDbIsEmpty();

    @NonNull List<ManeLogUserBean> getAll();
}
