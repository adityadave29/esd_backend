package com.coursereg.coursereg.config;

import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.user.OAuth2User;

public class EmailPrefixValidatingOAuth2UserService implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {
    private final DefaultOAuth2UserService delegate = new DefaultOAuth2UserService();
    private final String requiredPrefix;

    public EmailPrefixValidatingOAuth2UserService(String requiredPrefix) {
        this.requiredPrefix = requiredPrefix == null ? "" : requiredPrefix.toLowerCase();
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User user = delegate.loadUser(userRequest);
        Object emailObj = user.getAttributes().get("email");
        String email = emailObj == null ? null : String.valueOf(emailObj);
        if (email == null || !email.toLowerCase().startsWith(requiredPrefix)) {
            throw new OAuth2AuthenticationException(
                new OAuth2Error("invalid_user", "Email does not satisfy login policy", null)
            );
        }
        return user;
    }
}
