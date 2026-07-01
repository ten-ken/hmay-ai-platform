package com.hmay.auth.mapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface SysUserRoleMapper {
    @Select("SELECT r.role_name FROM sys_user_role ur " +
            "JOIN sys_role r ON ur.role_id = r.id " +
            "WHERE ur.user_id = #{userId} ORDER BY r.role_sort")
    List<String> selectRoleNamesByUserId(Long userId);
    
    @Select("SELECT ur.user_id FROM sys_user_role ur WHERE ur.role_id = #{roleId}")
    List<Long> selectUserIdsByRoleId(Long roleId);
    
    @Insert("INSERT INTO sys_user_role(role_id, user_id) VALUES(#{roleId}, #{userId})")
    void insertUserRole(@Param("roleId") Long roleId, @Param("userId") Long userId);
    
    @Delete("DELETE FROM sys_user_role WHERE role_id = #{roleId} AND user_id = #{userId}")
    void deleteUserRole(@Param("roleId") Long roleId, @Param("userId") Long userId);
    
    @Delete("DELETE FROM sys_user_role WHERE role_id = #{roleId}")
    void deleteByRoleId(Long roleId);
}
