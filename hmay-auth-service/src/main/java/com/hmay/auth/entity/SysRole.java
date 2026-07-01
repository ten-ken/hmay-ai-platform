package com.hmay.auth.entity;
import com.baomidou.mybatisplus.annotation.TableName;
import com.hmay.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_role")
public class SysRole extends BaseEntity {
    private String roleName; private String roleKey; private Integer roleSort;
    private Integer dataScope; private Integer status; private String remark;
}
