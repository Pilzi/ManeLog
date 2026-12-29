package com.lytanic.service.service.impl;

import com.lytanic.database.domain.ManeLogUserEntity;
import com.lytanic.database.enums.ManeLogRole;
import com.lytanic.database.worker.ManeLogUserWorker;
import com.lytanic.exception.EmailAlreadyRegisteredException;
import com.lytanic.exception.InvalidPasswordException;
import com.lytanic.exception.InvalidRegistrationException;
import com.lytanic.exception.InvalidUserOrPasswordException;
import com.lytanic.service.bean.LoginRequestBean;
import com.lytanic.service.bean.ResetPasswordRequestBean;
import com.lytanic.service.service.AuthService;
import jakarta.transaction.Transactional;
import org.apache.commons.validator.routines.EmailValidator;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.authentication.password.CompromisedPasswordChecker;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static com.lytanic.service.service.impl.ManeLogUserServiceImpl.DEFAULT_USER_NAME;
import static com.lytanic.service.service.impl.ManeLogUserServiceImpl.DEFAULT_USER_PASSWORD;

@NullMarked
@Service
public class AuthServiceImpl implements AuthService {
    public static final int MINIMAL_PASSWORD_LENGTH = 12;

    private final ManeLogUserWorker manelogUserWorker;

    private final PasswordEncoder passwordEncoder;

    private final CompromisedPasswordChecker passwordChecker;

    public AuthServiceImpl(ManeLogUserWorker manelogUserWorker,
                           PasswordEncoder passwordEncoder,
                           CompromisedPasswordChecker passwordChecker) {
        this.manelogUserWorker = manelogUserWorker;
        this.passwordEncoder = passwordEncoder;
        this.passwordChecker = passwordChecker;
    }

    @Override
    public boolean login(LoginRequestBean loginRequest) {
        Optional<ManeLogUserEntity> optionalUser = manelogUserWorker.find(loginRequest.email());
         if (optionalUser.isEmpty()) {
             throw new InvalidUserOrPasswordException();
         }
        ManeLogUserEntity databaseUser = optionalUser.orElseThrow();

        String databasePassword = databaseUser.getSecret();

        if (!passwordMatches(loginRequest.password(), databasePassword)){
            throw new InvalidUserOrPasswordException();
        }

        return true;
    }

    @Transactional
    @Override
    public void register(String email,
                         String secret,
                         ManeLogRole role,
                         boolean forceSecretChange) {
        boolean isEmailValid = EmailValidator.getInstance().isValid(email);

        if (!isEmailValid) {
            throw new InvalidRegistrationException("Please enter a valid e-mail address");
        }

        if (secret.length() < MINIMAL_PASSWORD_LENGTH) {
            throw new InvalidRegistrationException("The password must be at least " + MINIMAL_PASSWORD_LENGTH + " characters long");
        }

        if (passwordChecker.check(secret).isCompromised()) {
            throw new InvalidRegistrationException("This password appeared in a data breach. Please choose another one");
        }


        if (manelogUserWorker.isPresent(email)) {
            throw new EmailAlreadyRegisteredException();
        }

        String encodedPassword = passwordEncoder.encode(secret);

        manelogUserWorker.save(new ManeLogUserEntity(email, encodedPassword, role, forceSecretChange));
    }

    @Override
    public boolean passwordMatches(String plainPassword, String databasePassword) {
        return passwordEncoder.matches(plainPassword, databasePassword);
    }

    @Transactional
    @Override
    public Boolean onlyAdminAccountExists() {
        Long userCount = manelogUserWorker.countAll();

        if (userCount != 1) {
            return false;
        }

        Optional<ManeLogUserEntity> maneLogUserEntityOptional = manelogUserWorker.find(DEFAULT_USER_NAME);

        if (maneLogUserEntityOptional.isEmpty()) {
            return false;
        }

        ManeLogUserEntity entity = maneLogUserEntityOptional.get();

       return passwordEncoder.matches(DEFAULT_USER_PASSWORD, entity.getSecret());
    }

    @Transactional
    @Override
    public void resetPassword(String email, ResetPasswordRequestBean req) {
        String encodedSecret = manelogUserWorker.findSecret(email);
        if (!passwordEncoder.matches(req.secretBefore(), encodedSecret)) {
            throw new InvalidPasswordException();
        } else {
            manelogUserWorker.setSecret(email, passwordEncoder.encode(req.secretAfter()));
        }
    }
}
