package com.lytanic.service.bean.user;

import com.lytanic.database.bean.ManeLogUserBean;
import org.jspecify.annotations.NonNull;

import java.util.List;

public record UserListResponseBean(@NonNull List<ManeLogUserBean> users) {
}
