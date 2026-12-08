package com.lytanic.security.config;

import com.lytanic.database.bean.ManeLogUserBean;
import com.lytanic.database.domain.ManelogUserEntity;
import com.lytanic.database.util.ManeLogUserUtil;
import com.lytanic.database.worker.ManelogUserWorker;
import com.lytanic.service.services.JwtService;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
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
import java.util.List;
import java.util.Optional;

import static com.lytanic.service.services.impl.JwtServiceImpl.FULL_API_ACCESS_AUDIENCE;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    @Nonnull
    private final JwtService jwtService;

    @Nonnull
    private final ManelogUserWorker manelogUserWorker;

    @Autowired
    public JwtAuthFilter(@Nonnull JwtService jwtService,
                         @Nonnull ManelogUserWorker manelogUserWorker) {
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

        String token = getTokenByHeader(request);
        String userEmail = null;
        boolean audience = false;

        if (token != null && !token.isBlank()) {
            try {
                userEmail = jwtService.extractEmail(token);
                audience = jwtService.containAudience(token, FULL_API_ACCESS_AUDIENCE) && jwtService.isAccessToken(token);
            } catch (ExpiredJwtException e) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");
                response.getWriter().write("{\"error\": \"Token expired\"}");
                return;
            } catch (JwtException | IllegalArgumentException e) {
                audience = false;
            }
        }

        if (!audience) {
            filterChain.doFilter(request, response);
            return;
        }

        if (SecurityContextHolder.getContext().getAuthentication() == null) {
            Optional<ManelogUserEntity> optionalUser = manelogUserWorker.find(userEmail);

            optionalUser.ifPresent(userEntity -> {
                ManeLogUserBean userBean = ManeLogUserUtil.entityToBean(userEntity);

                if (jwtService.validateToken(token, userBean.email())) {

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

    @Nullable
    public static String getTokenByHeader(@Nonnull HttpServletRequest request) {
        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }

        return null;
    }

}