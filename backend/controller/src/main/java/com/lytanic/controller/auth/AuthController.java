package com.lytanic.controller.auth;

import com.lytanic.security.utils.CookieUtil;
import com.lytanic.service.bean.AuthResponseBean;
import com.lytanic.service.bean.LoginRequestBean;
import com.lytanic.service.bean.UserResponseBean;
import com.lytanic.service.service.AuthService;
import com.lytanic.service.service.JwtService;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NullMarked;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@NullMarked
@Controller
@RequestMapping(value = "/auth")
public class AuthController {
    private final AuthService authService;

    private final JwtService jwtService;

    public AuthController(AuthService authService,
                          JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponseBean> register() {
        throw new RuntimeException("not implemented yet");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseBean> login(@RequestBody LoginRequestBean req,
                                                  HttpServletResponse res) {
        boolean login = authService.login(req);

        if (login) {
            String accessToken = jwtService.generateAccessToken(req.email());
            String refreshToken = jwtService.generateRefreshToken(req.email());

            CookieUtil.addAccessCookie(res, accessToken);
            CookieUtil.addRefreshCookie(res, refreshToken);

            return ResponseEntity.ok(
                    new AuthResponseBean(refreshToken,
                            accessToken,
                            new UserResponseBean(req.email())));
        }
        throw new RuntimeException("not implemented yet");
    }

    @GetMapping("/logout")
    public ResponseEntity<Boolean> logout(HttpServletResponse res) {
        CookieUtil.removeAccessCookie(res);
        CookieUtil.removeRefreshCookie(res);
        return ResponseEntity.ok(true);
    }

    @GetMapping("/check")
    public ResponseEntity<Boolean> checkAuth() {
        return ResponseEntity.ok(true);
    }

    @GetMapping("/show/default/login/credentials")
    public ResponseEntity<Boolean> showDefaultLoginCredentials() {
        return ResponseEntity.ok(authService.onlyAdminAccountExists());
    }
}
