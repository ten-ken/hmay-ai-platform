package com.hmay.common.constant;

/**
 * Permission identifiers for @PreAuthorize checks.
 * Format: {module}:{resource}:{action}
 */
public interface PermissionConstant {
    // ── User Management ──
    String USER_LIST   = "system:user:list";
    String USER_CREATE = "system:user:create";
    String USER_UPDATE = "system:user:update";
    String USER_DELETE = "system:user:delete";

    // ── Role Management ──
    String ROLE_LIST   = "system:role:list";
    String ROLE_CREATE = "system:role:create";
    String ROLE_UPDATE = "system:role:update";
    String ROLE_DELETE = "system:role:delete";

    // ── Menu Management ──
    String MENU_LIST   = "system:menu:list";
    String MENU_CREATE = "system:menu:create";
    String MENU_UPDATE = "system:menu:update";
    String MENU_DELETE = "system:menu:delete";

    // ── Dept Management ──
    String DEPT_LIST   = "system:dept:list";
    String DEPT_CREATE = "system:dept:create";
    String DEPT_UPDATE = "system:dept:update";
    String DEPT_DELETE = "system:dept:delete";

    // ── Dict Management ──
    String DICT_LIST   = "system:dict:list";
    String DICT_CREATE = "system:dict:create";

    // ── Order Management (B服务业务) ──
    String ORDER_LIST   = "biz:order:list";
    String ORDER_CREATE = "biz:order:create";
    String ORDER_UPDATE = "biz:order:update";
    String ORDER_DELETE = "biz:order:delete";
}
