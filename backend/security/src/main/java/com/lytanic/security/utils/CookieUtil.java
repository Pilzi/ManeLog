package com.lytanic.security.utils;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class CookieUtil {
    public static final String MANELOG_ACCESS_COOKIE_NAME = "manelog-access-token";
    private static final String MANELOG_REFRESH_COOKIE_NAME = "manelog-refresh-token";

    private static void addCookie(HttpServletResponse res,
                                  String cookieName,
                                  String token) {
        Cookie newCookie = new Cookie(cookieName, token);
        res.addCookie(newCookie);
    }

    public static void addAccessCookie(HttpServletResponse res,
                                       String token) {
        addCookie(res, MANELOG_ACCESS_COOKIE_NAME, token);
    }

    public static void addRefreshCookie(HttpServletResponse res,
                                        String token) {
        addCookie(res, MANELOG_REFRESH_COOKIE_NAME, token);
    }
}
