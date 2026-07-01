package com.hmay.auth.mapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface SysPermissionMapper {
    /** Get all permission identifiers for a user via user-role-menu mappings */
    @Select("""
        SELECT DISTINCT m.perms FROM sys_role_menu rm
        JOIN sys_menu m ON rm.menu_id = m.id
        WHERE rm.role_id IN (
            SELECT ur.role_id FROM sys_user_role ur WHERE ur.user_id = #{userId}
        )
        AND m.perms IS NOT NULL AND m.perms != ''
    """)
    List<String> selectPermissionsByUserId(Long userId);
}
