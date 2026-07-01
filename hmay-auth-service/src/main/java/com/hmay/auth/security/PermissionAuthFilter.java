package com.hmay.auth.security;
import com.hmay.common.constant.SecurityConstant;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 权限过滤器 — 从网关注入的 Header 中解析用户身份和权限
 * 网关校验 JWT 后，将 X-User-Id / X-User-Permissions 注入请求头
 */
@Slf4j
@Component
public class PermissionAuthFilter extends OncePerRequestFilter {
    
    // All known permission identifiers for admin wildcard expansion
    private static final List<String> ALL_PERMISSIONS = List.of(
        "system:user:list", "system:user:create", "system:user:update", "system:user:delete",
        "system:role:list", "system:role:create", "system:role:update", "system:role:delete",
        "system:menu:list", "system:menu:create", "system:menu:update", "system:menu:delete",
        "system:dept:list", "system:dept:create", "system:dept:update", "system:dept:delete",
        "system:dict:list", "system:dict:create",
        "biz:order:list", "biz:order:create", "biz:order:update", "biz:order:delete"
    );

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        String userIdStr = request.getHeader(SecurityConstant.USER_ID);
        if (userIdStr != null && !userIdStr.isEmpty()) {
            Long userId = Long.valueOf(userIdStr);
            String permsHeader = request.getHeader(SecurityConstant.USER_PERMS);
            List<String> authorities;
            if (permsHeader != null && !permsHeader.isEmpty()) {
                authorities = Arrays.stream(permsHeader.split(","))
                    .map(String::trim)
                    .filter(p -> !p.isEmpty())
                    .collect(Collectors.toList());
                // Admin wildcard: expand * to all known permissions
                if (authorities.contains("*")) {
                    authorities = ALL_PERMISSIONS;
                }
            } else {
                authorities = List.of();
            }
            
            List<SimpleGrantedAuthority> grantedAuths = authorities.stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
            UsernamePasswordAuthenticationToken auth = 
                new UsernamePasswordAuthenticationToken(userId, null, grantedAuths);
            SecurityContextHolder.getContext().setAuthentication(auth);
        }
        chain.doFilter(request, response);
    }
}
