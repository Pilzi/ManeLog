package com.lytanic.security.config;

import com.lytanic.database.bean.ManeLogUserBean;
import com.lytanic.database.domain.ManeLogUserEntity;
import com.lytanic.database.util.ManeLogUserUtil;
import com.lytanic.database.worker.ManeLogUserWorker;
import com.lytanic.service.service.JwtService;
import io.jsonwebtoken.JwtException;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static com.lytanic.security.utils.CookieUtil.MANELOG_ACCESS_COOKIE_NAME;
import static com.lytanic.service.service.impl.JwtServiceImpl.FULL_API_ACCESS_AUDIENCE;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    public static final String RESET_PASSWORD_ENDPOINT = "/reset/password";
    public static final String CHECK_ENDPOINT = "/check";
    public static final String AUTH_CONTROLLER_PATH = "/auth";

    @Nonnull
    private final JwtService jwtService;

    @Nonnull
    private final ManeLogUserWorker manelogUserWorker;

    @Autowired
    public JwtAuthFilter(@Nonnull JwtService jwtService,
                         @Nonnull ManeLogUserWorker manelogUserWorker) {
        this.jwtService = jwtService;
        this.manelogUserWorker = manelogUserWorker;
    }

    @Override
    protected void doFilterInternal(@Nonnull HttpServletRequest request,
                                    @Nonnull HttpServletResponse response,
                                    @Nonnull FilterChain filterChain) throws ServletException, IOException {
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            filterChain.doFilter(request, response);
            return;
        }

        String tokenByHeader = getTokenByHeader(request);
        String token = tokenByHeader == null ? getTokenByCookie(request) : tokenByHeader;
        String userEmail = null;
        boolean audience = false;

        if (token != null && !token.isBlank()) {
            try {
                userEmail = jwtService.extractEmail(token);
                audience = jwtService.containAudience(token, FULL_API_ACCESS_AUDIENCE) && jwtService.isAccessToken(token);
            } catch (JwtException | IllegalArgumentException _) {
            }
        }

        if (!audience) {
            filterChain.doFilter(request, response);
            return;
        }

        if (SecurityContextHolder.getContext().getAuthentication() == null) {
            Optional<ManeLogUserEntity> optionalUser = manelogUserWorker.find(userEmail);

            optionalUser.ifPresent(userEntity -> {
                ManeLogUserBean userBean = ManeLogUserUtil.entityToBean(userEntity);

                if (jwtService.validateToken(token, userBean.email()) && isNoPasswordChangeRequired(request, userBean)) {

                    List<GrantedAuthority> authorities = List.of(
                            new SimpleGrantedAuthority(userBean.role().name())
                    );

                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                            userBean,
                            null,
                            authorities);

                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            });
        }

        filterChain.doFilter(request, response);
    }

    private static boolean isNoPasswordChangeRequired(@NonNull HttpServletRequest request, ManeLogUserBean userBean) {
        return !userBean.forceSecretChange()
                || request.getServletPath().equals(AUTH_CONTROLLER_PATH + RESET_PASSWORD_ENDPOINT)
                || request.getServletPath().equals(AUTH_CONTROLLER_PATH  + CHECK_ENDPOINT);
    }

    @Nullable
    private String getTokenByCookie(@NonNull HttpServletRequest request) {
        if (request.getCookies() == null) {
            return null;
        }

        Optional<Cookie> matchingCookie = Arrays.stream(request.getCookies()).filter(cookie -> cookie.getName().equals(MANELOG_ACCESS_COOKIE_NAME)).findFirst();

        return matchingCookie.map(Cookie::getValue).orElse(null);
    }

    @Nullable
    public static String getTokenByHeader(@Nonnull HttpServletRequest request) {
        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }

        return null;
    }
}