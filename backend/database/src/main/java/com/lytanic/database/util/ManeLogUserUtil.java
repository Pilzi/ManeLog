package com.lytanic.database.util;

import com.lytanic.database.bean.ManeLogUserBean;
import com.lytanic.database.domain.ManelogUserEntity;
import jakarta.annotation.Nonnull;

public class ManeLogUserUtil {
    @Nonnull
    public static ManeLogUserBean entityToBean(@Nonnull ManelogUserEntity entity) {
        return new ManeLogUserBean(
                entity.getEmail(),
                entity.getRole()
        );
    }
}
