package com.lytanic.controller;

import com.lytanic.database.bean.ManeLogUserBean;
import com.lytanic.security.utils.CookieUtil;
import com.lytanic.service.bean.AuthResponseBean;
import com.lytanic.service.bean.LoginRequestBean;
import com.lytanic.service.bean.ResetPasswordRequestBean;
import com.lytanic.service.bean.UserResponseBean;
import com.lytanic.service.service.AuthService;
import com.lytanic.service.service.JwtService;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

import static com.lytanic.security.config.JwtAuthFilter.*;

@NullMarked
@Controller
@RequestMapping(value = AUTH_CONTROLLER_PATH)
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
                    new AuthResponseBean(refreshToken, accessToken));
        }
        throw new RuntimeException("not implemented yet");
    }

    @PostMapping(RESET_PASSWORD_ENDPOINT)
    public ResponseEntity<Boolean> resetPassword(HttpServletResponse res,
                                                 @RequestBody ResetPasswordRequestBean req,
                                                 Principal principal) {
        ManeLogUserBean user = extractUser(principal);
        authService.resetPassword(user.email(), req);
        CookieUtil.removeAccessAndRefreshCookie(res);
        return ResponseEntity.ok(true);
    }

    private static @Nullable ManeLogUserBean extractUser(Principal principal) {
        return (ManeLogUserBean) ((UsernamePasswordAuthenticationToken) principal).getPrincipal();
    }

    @GetMapping("/logout")
    public ResponseEntity<Boolean> logout(HttpServletResponse res) {
        CookieUtil.removeAccessAndRefreshCookie(res);
        return ResponseEntity.ok(true);
    }

    @GetMapping(CHECK_ENDPOINT)
    public ResponseEntity<UserResponseBean> checkAuth(Principal principal) {
        ManeLogUserBean user = extractUser(principal);
        return ResponseEntity.ok(new UserResponseBean(user.email(), user.forceSecretChange(), user.role()));
    }

    @GetMapping("/show/default/login/credentials")
    public ResponseEntity<Boolean> showDefaultLoginCredentials() {
        return ResponseEntity.ok(authService.onlyAdminAccountExists());
    }
}
