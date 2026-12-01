package com.lytanic.controller.auth;

import com.lytanic.service.bean.LoginRequestBean;
import com.lytanic.service.services.AuthService;
import org.jspecify.annotations.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(value = "/auth")
public class AuthController {
    @NonNull
    private final AuthService authService;

    public AuthController(@NonNull AuthService authService) {
        this.authService = authService;
    }

    @NonNull
    @PostMapping("/login")
    public ResponseEntity<Boolean> login(@RequestBody LoginRequestBean req) {
        return ResponseEntity.ok(authService.login(req).isBlank());
    }
}
