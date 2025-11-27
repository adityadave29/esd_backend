package com.coursereg.coursereg.config;

import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;

public class EmailPrefixValidatingOidcUserService implements OAuth2UserService<OidcUserRequest, OidcUser> {
    private final OidcUserService delegate = new OidcUserService();
    private final String requiredPrefix;

    public EmailPrefixValidatingOidcUserService(String requiredPrefix) {
        this.requiredPrefix = requiredPrefix == null ? "" : requiredPrefix.toLowerCase();
    }

    @Override
    public OidcUser loadUser(OidcUserRequest userRequest) throws OAuth2AuthenticationException {
        OidcUser user = delegate.loadUser(userRequest);
        String email = user.getEmail();
        if (email == null || !email.toLowerCase().startsWith(requiredPrefix)) {
            throw new OAuth2AuthenticationException(
                new OAuth2Error("invalid_user", "Email does not satisfy login policy", null)
            );
        }
        return user;
    }
}
