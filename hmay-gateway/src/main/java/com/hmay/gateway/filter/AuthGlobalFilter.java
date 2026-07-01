package com.hmay.gateway.filter;
import com.hmay.common.constant.SecurityConstant;
import com.hmay.common.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import java.util.List;

@Slf4j
@Component
public class AuthGlobalFilter implements GlobalFilter, Ordered {
    private static final List<String> WHITE_LIST = List.of("/auth/login", "/auth/captcha", "/auth/refresh", "/ai/chat");

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getURI().getPath();
        if (WHITE_LIST.stream().anyMatch(w -> path.contains(w))) { return chain.filter(exchange); }

        String token = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (token == null || !token.startsWith(SecurityConstant.BEARER)) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }
        try {
            Claims claims = JwtUtils.parse(token);
            // Extract permissions from JWT
            List<String> permissions = claims.get("permissions", List.class);
            if (permissions == null) permissions = List.of();
            List<String> finalPermissions = permissions;
            exchange = exchange.mutate()
                .request(r -> r.header(SecurityConstant.USER_ID, claims.getSubject())
                    .header(SecurityConstant.USER_ROLES, String.join(",", claims.get("roles", List.class)))
                    .header(SecurityConstant.USER_PERMS, String.join(",", finalPermissions)))
                .build();
        } catch (Exception e) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }
        return chain.filter(exchange);
    }

    @Override
    public int getOrder() { return -100; }
}
