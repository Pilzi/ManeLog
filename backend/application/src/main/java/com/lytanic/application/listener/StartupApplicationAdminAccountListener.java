package com.lytanic.application.listener;

import com.lytanic.service.service.ManeLogUserService;
import org.jspecify.annotations.NullMarked;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@NullMarked
public class StartupApplicationAdminAccountListener {
    private final ManeLogUserService maneLogUserService;

    public StartupApplicationAdminAccountListener(ManeLogUserService maneLogUserService) {
        this.maneLogUserService = maneLogUserService;
    }

    @EventListener
    public void onApplicationEvent(ContextRefreshedEvent event) {
        maneLogUserService.createAdminUserIfNotDbIsEmpty();
    }
}