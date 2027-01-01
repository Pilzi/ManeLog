package com.lytanic.controller;

import com.lytanic.database.enums.ManeLogRole;
import com.lytanic.service.bean.user.CreateUserBean;
import com.lytanic.service.bean.user.UserListResponseBean;
import com.lytanic.service.service.AuthService;
import com.lytanic.service.service.UserService;
import org.jspecify.annotations.NullMarked;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@NullMarked
@Controller
@RequestMapping(value = "/user")
public class UserController {

    private final UserService userService;
    private final AuthService authService;

    public UserController(UserService userService, AuthService authService) {
        this.userService = userService;
        this.authService = authService;
    }

    @GetMapping
    public ResponseEntity<UserListResponseBean> getAll() {
        return ResponseEntity.ok(new UserListResponseBean(userService.getAll()));
    }

    @ResponseStatus(HttpStatus.OK)
    @PostMapping("/create/new")
    public void createNewUser(@RequestBody CreateUserBean req) {
        authService.register(req.email(), req.password(), ManeLogRole.MEMBER, true);
    }
}
