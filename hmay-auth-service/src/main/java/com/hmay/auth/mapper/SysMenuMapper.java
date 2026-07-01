package com.hmay.auth.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hmay.auth.entity.SysMenu;
import java.util.List;
public interface SysMenuMapper extends BaseMapper<SysMenu> {
    @SuppressWarnings("unchecked")
    default List<SysMenu> selectByRoleIds(List<Long> roleIds) {
        return this.selectList(new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<SysMenu>()
            .inSql(SysMenu::getId, "SELECT menu_id FROM sys_role_menu WHERE role_id IN (" +
                String.join(",", roleIds.stream().map(String::valueOf).toList()) + ")"));
    }
}
