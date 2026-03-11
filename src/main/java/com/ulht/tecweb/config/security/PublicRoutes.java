package com.ulht.tecweb.config.security;

import org.springframework.util.AntPathMatcher;

public class PublicRoutes {
    private static final AntPathMatcher antPathMatcher = new AntPathMatcher();

    public static final String[] AUTH_WHITELIST = {
            "/api/auth/login",
            "/api/auth/refresh",
            "/api/auth/authenticated",
            "/api/user/register",
            "/api/configs/all",
            "/api/institution/all"
    };

    public static boolean isPublicPath(String requestURI) {
        for (String path : AUTH_WHITELIST) {
            if (antPathMatcher.match(path, requestURI)) {
                return true;
            }
        }
        return false;
    }
}
