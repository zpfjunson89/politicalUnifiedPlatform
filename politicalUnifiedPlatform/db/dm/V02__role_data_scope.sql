-- =============================================================
-- V02__role_data_scope.sql
-- 模块：A2 角色与数据权限
-- 内容：角色自定义数据范围部门表（data_scope=4 时生效）
--       角色数据范围类型复用 S_ROLE_INFO.data_scope:
--       1-全部 2-本部门 3-本部门及子部门 4-自定义
-- 数据库：达梦 DM8；执行前需确认
-- =============================================================

CREATE TABLE s_role_data_scope_dept (
    id          BIGINT IDENTITY(1,1) NOT NULL,
    role_id     INT          NOT NULL,              -- 角色ID（S_ROLE_INFO.id）
    dept_id     VARCHAR(64)  NOT NULL,              -- 部门ID（S_DEPARTMENT_INFO.id）
    create_time TIMESTAMP,
    CONSTRAINT pk_s_role_data_scope_dept PRIMARY KEY (id)
);

CREATE INDEX idx_rdsd_role ON s_role_data_scope_dept (role_id);

COMMENT ON TABLE  s_role_data_scope_dept IS '角色自定义数据范围部门表';
COMMENT ON COLUMN s_role_data_scope_dept.role_id IS '角色ID，关联 S_ROLE_INFO.id';
COMMENT ON COLUMN s_role_data_scope_dept.dept_id IS '部门ID，关联 S_DEPARTMENT_INFO.id';
