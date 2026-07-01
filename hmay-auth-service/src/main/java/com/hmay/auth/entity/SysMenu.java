package com.hmay.auth.entity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.hmay.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.ArrayList;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_menu")
public class SysMenu extends BaseEntity {
    private Long parentId; private String menuName; private Integer menuType;
    private String path; private String component; private String perms;
    private String icon; private Integer orderNum; private Integer status;
    @TableField(exist = false)
    private List<SysMenu> children = new ArrayList<>();
}
