package com.hmay.auth.service;
import com.hmay.auth.entity.SysUser;
import com.hmay.auth.mapper.SysUserMapper;
import com.hmay.auth.mapper.SysPermissionMapper;
import com.hmay.common.constant.SecurityConstant;
import com.hmay.common.exception.BizException;
import com.hmay.common.utils.JwtUtils;
import com.hmay.common.utils.RedisUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final SysUserMapper userMapper;
    private final SysPermissionMapper permissionMapper;
    private final RedisUtils redisUtils;
    private final PasswordEncoder passwordEncoder;

    public String login(String username, String password) {
        SysUser user = userMapper.selectOne(
            new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getUsername, username));
        if (user == null) throw new BizException(401, "用户不存在");
        if (user.getStatus() != null && user.getStatus() == 0) throw new BizException(401, "账号已禁用");
        if (!passwordEncoder.matches(password, user.getPassword())) throw new BizException(401, "密码错误");
        // Fetch user's permissions from role-menu mappings
        List<String> perms = permissionMapper.selectPermissionsByUserId(user.getId());
        // Admin: no explicit permissions → grant wildcard
        if (perms == null || perms.isEmpty()) {
            perms = List.of("*");
        }
        
        String access = JwtUtils.sign(user.getId(), username, List.of(), perms, SecurityConstant.ACCESS_TOKEN_EXPIRE);
        String refresh = JwtUtils.sign(user.getId(), username, List.of(), perms, SecurityConstant.REFRESH_TOKEN_EXPIRE);
        redisUtils.set(SecurityConstant.REFRESH_TOKEN + user.getId(), refresh, SecurityConstant.REFRESH_TOKEN_EXPIRE, TimeUnit.SECONDS);
        return access;
    }
    
    /** Return current user info with permissions */
    public SysUser getUserById(Long id) { return userMapper.selectById(id); }
    
    public List<String> getUserPermissions(Long id) { return permissionMapper.selectPermissionsByUserId(id); }
}
