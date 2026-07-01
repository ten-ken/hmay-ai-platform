-- ============================================================
-- hmay-ai-platform 完整数据库初始化脚本
-- 默认密码:  123456  (BCrypt)
-- 默认用户:  superadmin / test
-- ============================================================

CREATE DATABASE IF NOT EXISTS hmay_auth DEFAULT CHARSET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS hmay_business DEFAULT CHARSET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS seata DEFAULT CHARSET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- ============================================================
-- 1. hmay_auth 库 —— A服务(认证授权服务) 专属
--    包含: sys_user, sys_role, sys_menu, sys_dept,
--          sys_user_role, sys_role_menu, sys_role_dept,
--          sys_dict_type, sys_dict_data
-- ============================================================
USE hmay_auth;

-- ---------- 用户表 ----------
CREATE TABLE IF NOT EXISTS sys_user (
    id              BIGINT       NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    username        VARCHAR(64)  NOT NULL                COMMENT '用户名',
    password        VARCHAR(256) NOT NULL                COMMENT '密码(BCrypt)',
    nickname        VARCHAR(64)  DEFAULT NULL            COMMENT '昵称',
    email           VARCHAR(128) DEFAULT NULL            COMMENT '邮箱',
    phone           VARCHAR(20)  DEFAULT NULL            COMMENT '手机号',
    avatar          VARCHAR(256) DEFAULT NULL            COMMENT '头像',
    status          INT          DEFAULT 1               COMMENT '状态(1:正常 0:禁用)',
    dept_id         BIGINT       DEFAULT NULL            COMMENT '部门ID',
    create_by       VARCHAR(64)  DEFAULT NULL            COMMENT '创建人',
    create_time     DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by       VARCHAR(64)  DEFAULT NULL            COMMENT '更新人',
    update_time     DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    del_flag        INT          DEFAULT 0               COMMENT '删除标志(0:正常 1:删除)',
    PRIMARY KEY (id),
    UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ---------- 角色表 ----------
CREATE TABLE IF NOT EXISTS sys_role (
    id              BIGINT       NOT NULL AUTO_INCREMENT COMMENT '角色ID',
    role_name       VARCHAR(64)  NOT NULL                COMMENT '角色名称',
    role_key        VARCHAR(64)  NOT NULL                COMMENT '权限字符',
    role_sort       INT          DEFAULT 0               COMMENT '显示顺序',
    data_scope      INT          DEFAULT 1               COMMENT '数据范围(1:全部 2:自定义 3:本部门 4:本部门及以下 5:仅本人)',
    status          INT          DEFAULT 1               COMMENT '状态(1:正常 0:禁用)',
    remark          VARCHAR(256) DEFAULT NULL            COMMENT '备注',
    create_by       VARCHAR(64)  DEFAULT NULL,
    create_time     DATETIME     DEFAULT CURRENT_TIMESTAMP,
    update_by       VARCHAR(64)  DEFAULT NULL,
    update_time     DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    del_flag        INT          DEFAULT 0,
    PRIMARY KEY (id),
    UNIQUE KEY uk_role_key (role_key)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色表';

-- ---------- 菜单表 ----------
CREATE TABLE IF NOT EXISTS sys_menu (
    id              BIGINT       NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
    parent_id       BIGINT       DEFAULT 0               COMMENT '父菜单ID',
    menu_name       VARCHAR(64)  NOT NULL                COMMENT '菜单名称',
    menu_type       INT          DEFAULT 2               COMMENT '菜单类型(1:目录 2:菜单 3:按钮)',
    path            VARCHAR(128) DEFAULT NULL            COMMENT '路由地址',
    component       VARCHAR(128) DEFAULT NULL            COMMENT '组件路径',
    perms           VARCHAR(128) DEFAULT NULL            COMMENT '权限标识',
    icon            VARCHAR(64)  DEFAULT NULL            COMMENT '图标',
    order_num       INT          DEFAULT 0               COMMENT '显示顺序',
    status          INT          DEFAULT 1               COMMENT '状态(1:正常 0:禁用)',
    create_by       VARCHAR(64)  DEFAULT NULL,
    create_time     DATETIME     DEFAULT CURRENT_TIMESTAMP,
    update_by       VARCHAR(64)  DEFAULT NULL,
    update_time     DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    del_flag        INT          DEFAULT 0,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜单表';

-- ---------- 部门表 ----------
CREATE TABLE IF NOT EXISTS sys_dept (
    id              BIGINT       NOT NULL AUTO_INCREMENT COMMENT '部门ID',
    parent_id       BIGINT       DEFAULT 0               COMMENT '父部门ID',
    dept_name       VARCHAR(64)  NOT NULL                COMMENT '部门名称',
    order_num       INT          DEFAULT 0               COMMENT '显示顺序',
    leader          VARCHAR(64)  DEFAULT NULL            COMMENT '负责人',
    phone           VARCHAR(20)  DEFAULT NULL            COMMENT '联系电话',
    status          INT          DEFAULT 1               COMMENT '状态(1:正常 0:禁用)',
    create_by       VARCHAR(64)  DEFAULT NULL,
    create_time     DATETIME     DEFAULT CURRENT_TIMESTAMP,
    update_by       VARCHAR(64)  DEFAULT NULL,
    update_time     DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    del_flag        INT          DEFAULT 0,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='部门表';

-- ---------- 用户-角色关联表 ----------
CREATE TABLE IF NOT EXISTS sys_user_role (
    user_id         BIGINT NOT NULL COMMENT '用户ID',
    role_id         BIGINT NOT NULL COMMENT '角色ID',
    PRIMARY KEY (user_id, role_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户-角色关联表';

-- ---------- 角色-菜单关联表 ----------
CREATE TABLE IF NOT EXISTS sys_role_menu (
    role_id         BIGINT NOT NULL COMMENT '角色ID',
    menu_id         BIGINT NOT NULL COMMENT '菜单ID',
    PRIMARY KEY (role_id, menu_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色-菜单关联表';

-- ---------- 角色-部门关联表 ----------
CREATE TABLE IF NOT EXISTS sys_role_dept (
    role_id         BIGINT NOT NULL COMMENT '角色ID',
    dept_id         BIGINT NOT NULL COMMENT '部门ID',
    PRIMARY KEY (role_id, dept_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色-部门关联表';

-- ---------- 字典类型表 ----------
CREATE TABLE IF NOT EXISTS sys_dict_type (
    id              BIGINT       NOT NULL AUTO_INCREMENT,
    dict_name       VARCHAR(64)  NOT NULL                COMMENT '字典名称',
    dict_type       VARCHAR(64)  NOT NULL                COMMENT '字典类型',
    status          INT          DEFAULT 1               COMMENT '状态(1:正常 0:禁用)',
    remark          VARCHAR(256) DEFAULT NULL,
    create_by       VARCHAR(64)  DEFAULT NULL,
    create_time     DATETIME     DEFAULT CURRENT_TIMESTAMP,
    update_by       VARCHAR(64)  DEFAULT NULL,
    update_time     DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    del_flag        INT          DEFAULT 0,
    PRIMARY KEY (id),
    UNIQUE KEY uk_dict_type (dict_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='字典类型表';

-- ---------- 字典数据表 ----------
CREATE TABLE IF NOT EXISTS sys_dict_data (
    id              BIGINT       NOT NULL AUTO_INCREMENT,
    dict_type       VARCHAR(64)  NOT NULL                COMMENT '字典类型',
    dict_label      VARCHAR(128) NOT NULL                COMMENT '字典标签',
    dict_value      VARCHAR(128) NOT NULL                COMMENT '字典键值',
    dict_sort       INT          DEFAULT 0               COMMENT '显示顺序',
    status          INT          DEFAULT 1               COMMENT '状态(1:正常 0:禁用)',
    remark          VARCHAR(256) DEFAULT NULL,
    create_by       VARCHAR(64)  DEFAULT NULL,
    create_time     DATETIME     DEFAULT CURRENT_TIMESTAMP,
    update_by       VARCHAR(64)  DEFAULT NULL,
    update_time     DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    del_flag        INT          DEFAULT 0,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='字典数据表';

-- ============================================================
-- 种子数据 —— hmay_auth
-- ============================================================

-- 用户 (密码: 123456, BCrypt)
INSERT INTO sys_user (id, username, password, nickname, email, phone, status, dept_id) VALUES
(1, 'superadmin', '$2a$10$N.ZOn9G6/YLFixAOPMg/h.z7pCu6v2XyFDtC4q.jeeGm/TEZyj3C6', '超级管理员', 'admin@hmay.com', '13800138000', 1, 1),
(2, 'test',       '$2a$10$N.ZOn9G6/YLFixAOPMg/h.z7pCu6v2XyFDtC4q.jeeGm/TEZyj3C6', '测试用户',   'test@hmay.com',  '13800138001', 1, 2);

-- 角色
INSERT INTO sys_role (id, role_name, role_key, role_sort, data_scope, status, remark) VALUES
(1, '系统管理员', 'admin', 1, 1, 1, '拥有所有权限'),
(2, '普通用户',   'user',  2, 5, 1, '仅查看权限');

-- 部门
INSERT INTO sys_dept (id, parent_id, dept_name, order_num, leader, phone, status) VALUES
(1, 0, '总公司', 1, '张总', '13800138000', 1),
(2, 1, '研发部', 1, '李工', '13800138001', 1),
(3, 1, '市场部', 2, '王经理', '13800138002', 1);

-- 菜单 (系统管理)
INSERT INTO sys_menu (id, parent_id, menu_name, menu_type, path, component, perms, icon, order_num, status) VALUES
-- 工作台
(1, 0, '工作台', 2, '/workbench', 'Workbench', NULL, 'home', 0, 1),
-- 系统管理目录
(10, 0, '系统管理', 1, 'system', NULL, NULL, 'settings', 1, 1),
(11, 10, '账号管理', 2, '/system/user', 'system/UserManagement', 'system:user:list', 'user', 1, 1),
(12, 10, '角色管理', 2, '/system/role', 'system/RoleManagement', 'system:role:list', 'role', 2, 1),
(13, 10, '机构管理', 2, '/system/dept', 'system/DeptManagement', 'system:dept:list', 'dept', 3, 1),
(14, 10, '菜单管理', 2, '/system/menu', 'system/MenuManagement', 'system:menu:list', 'menu', 4, 1),
(15, 10, '字典管理', 2, '/system/dict', 'system/DictManagement', 'system:dict:list', 'dict', 5, 1),
-- 账号管理按钮
(1101, 11, '新增', 3, NULL, NULL, 'system:user:create', NULL, 1, 1),
(1102, 11, '编辑', 3, NULL, NULL, 'system:user:update', NULL, 2, 1),
(1103, 11, '删除', 3, NULL, NULL, 'system:user:delete', NULL, 3, 1),
-- 角色管理按钮
(1201, 12, '新增', 3, NULL, NULL, 'system:role:create', NULL, 1, 1),
(1202, 12, '编辑', 3, NULL, NULL, 'system:role:update', NULL, 2, 1),
(1203, 12, '删除', 3, NULL, NULL, 'system:role:delete', NULL, 3, 1),
-- 菜单管理按钮
(1401, 14, '新增', 3, NULL, NULL, 'system:menu:create', NULL, 1, 1),
(1402, 14, '编辑', 3, NULL, NULL, 'system:menu:update', NULL, 2, 1),
(1403, 14, '删除', 3, NULL, NULL, 'system:menu:delete', NULL, 3, 1),
-- 机构管理按钮
(1301, 13, '新增', 3, NULL, NULL, 'system:dept:create', NULL, 1, 1),
(1302, 13, '编辑', 3, NULL, NULL, 'system:dept:update', NULL, 2, 1),
(1303, 13, '删除', 3, NULL, NULL, 'system:dept:delete', NULL, 3, 1),
-- 字典管理按钮
(1501, 15, '新增', 3, NULL, NULL, 'system:dict:create', NULL, 1, 1);

-- 菜单 (业务管理)
INSERT INTO sys_menu (id, parent_id, menu_name, menu_type, path, component, perms, icon, order_num, status) VALUES
-- 业务管理目录
(20, 0, '业务管理', 1, 'biz', NULL, NULL, 'chart', 2, 1),
(21, 20, '订单管理', 2, '/biz/order', 'biz/OrderManagement', 'biz:order:list', 'list', 1, 1),
-- 订单管理按钮
(2101, 21, '新增', 3, NULL, NULL, 'biz:order:create', NULL, 1, 1),
(2102, 21, '编辑', 3, NULL, NULL, 'biz:order:update', NULL, 2, 1),
(2103, 21, '删除', 3, NULL, NULL, 'biz:order:delete', NULL, 3, 1);

-- 用户-角色关联 (superadmin → admin, test → user)
INSERT INTO sys_user_role (user_id, role_id) VALUES
(2, 2);
-- 注: superadmin(id=1) 不绑定角色，登录时 perms 为空 → 自动获得通配符 * 权限

-- 角色-菜单关联 (普通用户: 工作台 + 系统管理目录 + 账号管理(只读) + 业务管理目录 + 订单管理(只读))
INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(2, 1),   -- 工作台
(2, 10),  -- 系统管理目录
(2, 11),  -- 账号管理(列表)
(2, 20),  -- 业务管理目录
(2, 21);  -- 订单管理(列表)
-- 注: admin 角色不绑定菜单，同 superadmin 逻辑走通配符

-- 字典类型
INSERT INTO sys_dict_type (id, dict_name, dict_type, status, remark) VALUES
(1, '系统状态', 'sys_status', 1, '通用状态'),
(2, '性别',     'sys_gender', 1, '用户性别'),
(3, '订单状态', 'biz_order_status', 1, '订单状态');

-- 字典数据
INSERT INTO sys_dict_data (dict_type, dict_label, dict_value, dict_sort) VALUES
('sys_status', '正常', '1', 1),
('sys_status', '禁用', '0', 2),
('sys_gender', '男',   '1', 1),
('sys_gender', '女',   '2', 2),
('sys_gender', '未知', '0', 3),
('biz_order_status', '待付款', '0', 1),
('biz_order_status', '已付款', '1', 2),
('biz_order_status', '已发货', '2', 3),
('biz_order_status', '已完成', '3', 4),
('biz_order_status', '已取消', '4', 5);


-- ============================================================
-- 2. hmay_business 库 —— B服务(业务服务) 专属
--    包含: biz_order, undo_log
-- ============================================================
USE hmay_business;

-- ---------- 订单表 ----------
CREATE TABLE IF NOT EXISTS biz_order (
    id              BIGINT        NOT NULL AUTO_INCREMENT COMMENT '订单ID',
    order_no        VARCHAR(64)   NOT NULL                COMMENT '订单编号',
    user_id         BIGINT        NOT NULL                COMMENT '下单用户ID(关联hmay_auth.sys_user)',
    product_name    VARCHAR(128)  NOT NULL                COMMENT '商品名称',
    quantity        INT           DEFAULT 1               COMMENT '数量',
    amount          DECIMAL(10,2) NOT NULL                COMMENT '订单金额',
    status          INT           DEFAULT 0               COMMENT '状态(0:待付款 1:已付款 2:已发货 3:已完成 4:已取消)',
    remark          VARCHAR(256)  DEFAULT NULL            COMMENT '备注',
    create_by       VARCHAR(64)   DEFAULT NULL,
    create_time     DATETIME      DEFAULT CURRENT_TIMESTAMP,
    update_by       VARCHAR(64)   DEFAULT NULL,
    update_time     DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    del_flag        INT           DEFAULT 0,
    PRIMARY KEY (id),
    UNIQUE KEY uk_order_no (order_no),
    KEY idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- ---------- 订单种子数据 ----------
INSERT INTO biz_order (id, order_no, user_id, product_name, quantity, amount, status, remark) VALUES
(1, 'ORD20260620001', 1, 'Spring Boot 3 企业级开发实战', 2,  99.80, 3, '超级管理员下单'),
(2, 'ORD20260620002', 2, 'Vue 3 前端工程化指南',         1,  59.00, 1, '测试用户下单'),
(3, 'ORD20260621001', 1, 'MySQL 8 性能调优手册',         3, 149.70, 2, NULL),
(4, 'ORD20260622001', 2, 'Redis 深度历险',               1,  79.00, 0, NULL),
(5, 'ORD20260623001', 1, 'Docker 容器化部署指南',        1,  89.00, 3, NULL);

-- ---------- Seata AT 模式 undo_log 表 ----------
CREATE TABLE IF NOT EXISTS undo_log (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    branch_id     BIGINT       NOT NULL,
    xid           VARCHAR(128) NOT NULL,
    context       VARCHAR(128) NOT NULL,
    rollback_info LONGBLOB     NOT NULL,
    log_status    INT          NOT NULL,
    log_created   DATETIME     NOT NULL,
    log_modified  DATETIME     NOT NULL,
    ext           VARCHAR(100) DEFAULT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY ux_undo_log (xid, branch_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Seata AT undo log';

-- 注: Seata TC 服务端需要 seata 库下的 global_table / branch_table / lock_table
-- 这些由 seata-server 首次启动自动创建,无需手动建
