package com.lytanic.application.listener;

import com.lytanic.service.service.UserService;
import org.jspecify.annotations.NullMarked;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@NullMarked
public class StartupApplicationAdminAccountListener {
    private final UserService userService;

    public StartupApplicationAdminAccountListener(UserService userService) {
        this.userService = userService;
    }

    @EventListener
    public void onApplicationEvent(ContextRefreshedEvent event) {
        userService.createAdminUserIfNotDbIsEmpty();
    }
}