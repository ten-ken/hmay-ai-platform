package com.hmay.auth.service;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hmay.auth.entity.SysRole;
import com.hmay.auth.mapper.SysRoleMapper;
import com.hmay.auth.mapper.SysUserRoleMapper;
import com.hmay.common.result.PageResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SysRoleService extends ServiceImpl<SysRoleMapper, SysRole> {
    private final SysUserRoleMapper userRoleMapper;
    
    public PageResult<SysRole> pageList(int page, int size, String keyword) {
        Page<SysRole> p = new Page<>(page, size);
        LambdaQueryWrapper<SysRole> w = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) w.like(SysRole::getRoleName, keyword);
        w.orderByAsc(SysRole::getRoleSort);
        Page<SysRole> r = page(p, w);
        return PageResult.of(r.getRecords(), r.getTotal());
    }
    
    public List<Long> getUserIdsByRoleId(Long roleId) {
        return userRoleMapper.selectUserIdsByRoleId(roleId);
    }
    
    public void assignUsers(Long roleId, List<Long> userIds) {
        userRoleMapper.deleteByRoleId(roleId);
        if (userIds != null && !userIds.isEmpty()) {
            for (Long uid : userIds) {
                userRoleMapper.insertUserRole(roleId, uid);
            }
        }
    }
}
