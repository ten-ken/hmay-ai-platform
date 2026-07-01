package com.hmay.auth.controller;
import com.hmay.auth.service.AuthService;
import com.hmay.auth.entity.SysUser;
import com.hmay.common.result.R;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public R<String> login(@RequestBody Map<String, String> body) {
        String token = authService.login(body.get("username"), body.get("password"));
        return R.success(token);
    }

    @GetMapping("/health")
    public R<String> health() { return R.success("ok"); }

    @GetMapping("/user-info")
    public R<Map<String, Object>> userInfo(@RequestHeader("X-User-Id") Long userId) {
        SysUser user = authService.getUserById(userId);
        if (user == null) return R.error("user not found");
        List<String> perms = authService.getUserPermissions(userId);
        Map<String, Object> info = new HashMap<>();
        info.put("user", Map.of(
            "id", user.getId(),
            "username", user.getUsername(),
            "nickname", user.getNickname() != null ? user.getNickname() : user.getUsername()
        ));
        info.put("permissions", perms);
        return R.success(info);
    }
}
