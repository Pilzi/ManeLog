package com.lytanic.security.utils;

import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NullMarked;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;

import java.time.Duration;

import static com.lytanic.service.service.impl.JwtServiceImpl.THIRTY_DAYS_MS;
import static com.lytanic.service.service.impl.JwtServiceImpl.THIRTY_MINUTES_IN_MS;

@NullMarked
public class CookieUtil {
    public static final String MANELOG_ACCESS_COOKIE_NAME = "manelog-access-token";
    private static final String MANELOG_REFRESH_COOKIE_NAME = "manelog-refresh-token";

    private static void addCookie(HttpServletResponse res,
                                  String cookieName,
                                  String token,
                                  Duration maxAge) {
        ResponseCookie cookie = ResponseCookie.from(cookieName, token)
                .httpOnly(true)
                .secure(true)
                .sameSite("Strict")
                .path("/")
                .maxAge(maxAge)
                .build();
        res.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }

    public static void addAccessCookie(HttpServletResponse res,
                                       String token) {
        addCookie(res, MANELOG_ACCESS_COOKIE_NAME, token, Duration.ofMillis(THIRTY_MINUTES_IN_MS));
    }

    public static void removeAccessCookie(HttpServletResponse res) {
        addCookie(res, MANELOG_ACCESS_COOKIE_NAME, "", Duration.ofMillis(0));
    }

    public static void removeRefreshCookie(HttpServletResponse res) {
        addCookie(res, MANELOG_REFRESH_COOKIE_NAME, "", Duration.ofMillis(0));
    }

    public static void addRefreshCookie(HttpServletResponse res,
                                        String token) {
        addCookie(res, MANELOG_REFRESH_COOKIE_NAME, token, Duration.ofMillis(THIRTY_DAYS_MS));
    }

    public static void removeAccessAndRefreshCookie(HttpServletResponse res) {
        CookieUtil.removeAccessCookie(res);
        CookieUtil.removeRefreshCookie(res);
    }
}
