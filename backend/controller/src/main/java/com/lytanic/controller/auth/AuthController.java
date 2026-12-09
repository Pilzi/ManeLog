package com.lytanic.controller.auth;

import com.lytanic.service.bean.AuthResponseBean;
import com.lytanic.service.bean.LoginRequestBean;
import com.lytanic.service.bean.UserResponseBean;
import com.lytanic.service.service.AuthService;
import com.lytanic.service.service.JwtService;
import jakarta.annotation.Nonnull;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping(value = "/auth")
public class AuthController {
    @NonNull
    private final AuthService authService;

    @Nonnull
    private final JwtService jwtService;

    public AuthController(@NonNull AuthService authService,
                          @Nonnull JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @Nonnull
    @PostMapping("/register")
    public ResponseEntity<AuthResponseBean> register() {
        throw new RuntimeException("not implemented yet");
    }

    @NonNull
    @PostMapping("/login")
    public ResponseEntity<AuthResponseBean> login(@RequestBody LoginRequestBean req) {
        boolean login = authService.login(req);

        if (login) {
            return ResponseEntity.ok(
                    new AuthResponseBean(jwtService.generateRefreshToken(req.email()),
                            jwtService.generateAccessToken(req.email()),
                            new UserResponseBean(req.email())));
        }
        throw new RuntimeException("not implemented yet");
    }

    @ResponseStatus(code =  HttpStatus.OK)
    @GetMapping("/check")
    public void checkAuth() {
    }
}
