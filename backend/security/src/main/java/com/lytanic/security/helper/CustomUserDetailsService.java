package com.lytanic.security.helper;

import com.lytanic.database.bean.ManeLogUserBean;
import com.lytanic.database.enums.ManeLogRole;
import com.lytanic.database.repository.ManelogUserRepository;
import com.lytanic.database.util.ManeLogUserUtil;
import jakarta.annotation.Nonnull;
import jakarta.transaction.Transactional;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Locale;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Nonnull
    private final ManelogUserRepository userRepository;

    public CustomUserDetailsService(@Nonnull ManelogUserRepository manelogUserRepository) {
        this.userRepository = manelogUserRepository;
    }

    @Nonnull
    @Transactional
    @Override
    public UserDetails loadUserByUsername(@Nonnull String email) throws UsernameNotFoundException {
        ManeLogUserBean user = userRepository.findManelogUserEntityByEmail(email.toLowerCase(Locale.ROOT))
                .map(ManeLogUserUtil::entityToBean)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new UserSession(user.email(), getAuthorities(user.role()));
    }

    private Collection<? extends GrantedAuthority> getAuthorities(@Nonnull ManeLogRole role) {
        return List.of(new SimpleGrantedAuthority(role.name()));
    }
}
