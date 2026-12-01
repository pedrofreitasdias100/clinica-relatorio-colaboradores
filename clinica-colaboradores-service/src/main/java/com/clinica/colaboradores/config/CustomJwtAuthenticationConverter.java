package com.clinica.colaboradores.config;

import java.util.List;
import java.util.Locale;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

@Component
public class CustomJwtAuthenticationConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        long userId;
        try {
            userId = Long.parseLong(jwt.getSubject());
        } catch (NumberFormatException exception) {
            throw new OAuth2AuthenticationException(new OAuth2Error("invalid_token"), "ID de usuário inválido no token.");
        }
        if (userId <= 0) {
            throw new OAuth2AuthenticationException(new OAuth2Error("invalid_token"), "ID de usuário inválido no token.");
        }
        String perfil = jwt.getClaimAsString("perfilNome");
        var authorities = perfil == null || perfil.isBlank()
                ? List.<SimpleGrantedAuthority>of()
                : List.of(new SimpleGrantedAuthority("ROLE_" + perfil.toUpperCase(Locale.ROOT)));
        return new JwtAuthenticationToken(jwt, authorities, Long.toString(userId));
    }
}
