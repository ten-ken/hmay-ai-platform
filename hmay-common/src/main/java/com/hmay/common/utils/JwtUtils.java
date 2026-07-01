package com.hmay.common.utils;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class JwtUtils {
    private static final String SECRET = "hmay-secret-key-must-be-at-least-256-bits-long-for-HS256!!!!";
    private static final SecretKey KEY = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    public static String sign(Long userId, String username, List<String> roles, List<String> permissions, long expireSec) {
        var builder = Jwts.builder()
            .subject(String.valueOf(userId))
            .claim("username", username)
            .claim("roles", roles)
            .claim("permissions", permissions != null ? permissions : List.of())
            .issuedAt(new Date());
        if (expireSec > 0) builder.expiration(new Date(System.currentTimeMillis() + expireSec * 1000));
        return builder
            .signWith(KEY)
            .compact();
    }

    public static Claims parse(String token) {
        return Jwts.parser().verifyWith(KEY).build()
            .parseSignedClaims(token.replace("Bearer ", ""))
            .getPayload();
    }

    public static boolean validate(String token) {
        try { parse(token); return true; } catch (Exception e) { return false; }
    }

    public static Long getUserId(String token) { return Long.valueOf(parse(token).getSubject()); }
    @SuppressWarnings("unchecked")
    public static List<String> getRoles(String token) { return parse(token).get("roles", List.class); }
    
    @SuppressWarnings("unchecked")
    public static List<String> getPermissions(String token) { 
        List<String> perms = parse(token).get("permissions", List.class);
        return perms != null ? perms : List.of();
    }
}
