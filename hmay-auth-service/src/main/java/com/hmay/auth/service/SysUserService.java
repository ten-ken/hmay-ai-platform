package com.hmay.auth.service;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hmay.auth.entity.SysUser;
import com.hmay.auth.mapper.SysUserMapper;
import com.hmay.auth.mapper.SysUserRoleMapper;
import com.hmay.common.result.PageResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SysUserService extends ServiceImpl<SysUserMapper, SysUser> {
    private final SysUserRoleMapper userRoleMapper;
    
    public PageResult<SysUser> pageList(int page, int size, String keyword, Long deptId) {
        Page<SysUser> p = new Page<>(page, size);
        LambdaQueryWrapper<SysUser> w = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) w.like(SysUser::getUsername, keyword).or().like(SysUser::getNickname, keyword);
        if (deptId != null && deptId > 0) w.eq(SysUser::getDeptId, deptId);
        w.orderByAsc(SysUser::getCreateTime);
        Page<SysUser> r = page(p, w);
        // Populate role names for each user
        if (r.getRecords() != null) {
            for (SysUser u : r.getRecords()) {
                u.setRoles(userRoleMapper.selectRoleNamesByUserId(u.getId()));
            }
        }
        return PageResult.of(r.getRecords(), r.getTotal());
    }

    public void toggleStatus(Long id) {
        SysUser user = getById(id);
        if (user != null) {
            user.setStatus(user.getStatus() == null || user.getStatus() == 0 ? 1 : 0);
            updateById(user);
        }
    }
}
