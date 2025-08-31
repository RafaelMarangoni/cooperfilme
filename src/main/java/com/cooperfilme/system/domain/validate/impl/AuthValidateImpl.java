package com.cooperfilme.system.domain.validate.impl;

import com.cooperfilme.system.domain.model.AuthDTO;
import com.cooperfilme.system.domain.validate.AuthValidate;
import com.cooperfilme.system.infrastructure.persistence.entity.UserRolesEntity;
import com.cooperfilme.system.infrastructure.persistence.repository.UserRolesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@RequiredArgsConstructor
public class AuthValidateImpl implements AuthValidate {

    private final UserRolesRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtEncoder jwtEncoder;

    @Override
    public AuthDTO loadUserByUsername(AuthDTO dto) throws UsernameNotFoundException {
        UserRolesEntity user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new BadCredentialsException("user or password is invalid!"));
        if (passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("user or password is invalid!");
        }

        var now = Instant.now();
        var expiresIn = 7200L;
        var claims = JwtClaimsSet.builder()
                .issuer("authentication")
                .subject(user.getName())
                .expiresAt(now.plusSeconds(expiresIn))
                .expiresAt(now.plusSeconds(expiresIn))
                .claim("ROLE", user.getRole())
                .claim("EMAIL", user.getEmail())
                .claim("NAME", user.getName())
                .build();

        var jwtValue = jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();

        return AuthDTO.builder().accessToken(jwtValue).expiresIn(expiresIn).build();
    }
}
