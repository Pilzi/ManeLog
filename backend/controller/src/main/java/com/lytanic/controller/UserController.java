package com.lytanic.controller;

import com.lytanic.service.bean.user.UserListResponseBean;
import com.lytanic.service.service.UserService;
import org.jspecify.annotations.NullMarked;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import static com.lytanic.security.config.JwtAuthFilter.AUTH_CONTROLLER_PATH;

@NullMarked
@Controller
@RequestMapping(value = "/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<UserListResponseBean> getAll() {
        return ResponseEntity.ok(new UserListResponseBean(userService.getAll()));
    }

}
