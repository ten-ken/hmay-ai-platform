package com.hmay.auth.controller;
import com.hmay.auth.entity.SysUser;
import com.hmay.auth.service.SysUserService;
import com.hmay.common.result.R;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 内部接口 — 供 B 服务通过 Feign + LoadBalancer 调用
 * 不经过网关，不走权限校验
 */
@RestController
@RequestMapping("/inner/user")
@RequiredArgsConstructor
public class InnerUserController {
    private final SysUserService sysUserService;

    /**
     * 批量获取用户ID→昵称映射 (B服务跨库数据回显)
     * 当 B 服务的订单数据只有 user_id 时，调用此接口获取用户名
     */
    @PostMapping("/getNamesByIds")
    public R<Map<Long, String>> getNamesByIds(@RequestBody Set<Long> ids) {
        if (ids == null || ids.isEmpty()) return R.success(Collections.emptyMap());
        List<SysUser> users = sysUserService.listByIds(ids);
        Map<Long, String> result = users.stream()
            .collect(Collectors.toMap(SysUser::getId, u -> u.getNickname() != null ? u.getNickname() : u.getUsername(), (a, b) -> a));
        return R.success(result);
    }
}
