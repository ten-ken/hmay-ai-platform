package com.hmay.common.constant;

public interface SecurityConstant {
    String AUTHORIZATION = "Authorization";
    String BEARER = "Bearer ";
    String USER_ID = "X-User-Id";
    String USER_ROLES = "X-User-Roles";
    String USER_PERMS = "X-User-Permissions";
    long ACCESS_TOKEN_EXPIRE = 7200;
    long REFRESH_TOKEN_EXPIRE = 604800;
    String REFRESH_TOKEN = "refresh:";
}