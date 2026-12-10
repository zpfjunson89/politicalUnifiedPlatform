-- =============================================================
-- V01__portal_person.sql
-- 模块：A1 组织与人员管理（门户管理）
-- 内容：1) 新建人员档案表 s_person_info
--       2) S_USER_INFO 增加 person_id 关联字段（可空，兼容存量账号）
-- 数据库：达梦 DM8（dev: jdbc:dm://127.0.0.1:5234/POLITICAL）
-- 说明：本脚本仅提交版本库，执行到数据库前需确认；重复执行前请先核对
-- =============================================================

-- 1. 人员档案表
CREATE TABLE s_person_info (
    id          BIGINT IDENTITY(1,1) NOT NULL,
    person_no   VARCHAR(50),                        -- 人员编号（为空时后端自动生成）
    name        VARCHAR(100) NOT NULL,              -- 姓名
    gender      VARCHAR(4),                         -- 性别: 1-男 2-女 0-未知
    mobile      VARCHAR(20),                        -- 手机号（加密存储）
    phone       VARCHAR(20),                        -- 办公电话
    email       VARCHAR(100),                       -- 邮箱
    id_card     VARCHAR(30),                        -- 证件号（加密存储）
    org_id      VARCHAR(64),                        -- 所属组织ID，关联 S_DEPARTMENT_INFO.id
    position    VARCHAR(100),                       -- 职务
    person_type VARCHAR(10) DEFAULT '1',            -- 人员类型: 1-公务员 2-事业 3-聘用 4-其他
    status      VARCHAR(2)  DEFAULT '1',            -- 状态: 1-在职 0-离职
    sort_order  INT         DEFAULT 0,              -- 排序号
    is_deleted  INT         DEFAULT 0,              -- 是否删除: 1-是 0-否（软删）
    create_time TIMESTAMP,
    update_time TIMESTAMP,
    create_by   VARCHAR(64),
    update_by   VARCHAR(64),
    remark      VARCHAR(500),
    CONSTRAINT pk_s_person_info PRIMARY KEY (id)
);

CREATE INDEX idx_person_org  ON s_person_info (org_id);
CREATE INDEX idx_person_name ON s_person_info (name);

COMMENT ON TABLE  s_person_info IS '人员档案表（A1 组织与人员分离）';
COMMENT ON COLUMN s_person_info.person_no   IS '人员编号';
COMMENT ON COLUMN s_person_info.name        IS '姓名';
COMMENT ON COLUMN s_person_info.gender      IS '性别: 1-男 2-女 0-未知';
COMMENT ON COLUMN s_person_info.mobile      IS '手机号（加密存储）';
COMMENT ON COLUMN s_person_info.phone       IS '办公电话';
COMMENT ON COLUMN s_person_info.email       IS '邮箱';
COMMENT ON COLUMN s_person_info.id_card     IS '证件号（加密存储）';
COMMENT ON COLUMN s_person_info.org_id      IS '所属组织ID，关联 S_DEPARTMENT_INFO.id';
COMMENT ON COLUMN s_person_info.position    IS '职务';
COMMENT ON COLUMN s_person_info.person_type IS '人员类型: 1-公务员 2-事业 3-聘用 4-其他';
COMMENT ON COLUMN s_person_info.status      IS '状态: 1-在职 0-离职';
COMMENT ON COLUMN s_person_info.is_deleted  IS '是否删除: 1-是 0-否';

-- 2. 账号关联人员（可空：存量账号无档案也可正常登录）
ALTER TABLE S_USER_INFO ADD person_id BIGINT;

COMMENT ON COLUMN S_USER_INFO.person_id IS '关联人员ID，对应 s_person_info.id（可空）';

-- 3. 账号所属部门类型统一：department_id 由 INT 调整为 VARCHAR(64)
--    原因：S_DEPARTMENT_INFO.id 为 VARCHAR，且 A1 新版组织管理使用非数字ID（如 D+时间戳），
--    INT 列无法存储；存量数字值将自动转为字符串，不影响历史数据。
ALTER TABLE S_USER_INFO MODIFY department_id VARCHAR(64);

COMMENT ON COLUMN S_USER_INFO.department_id IS '所属部门ID，关联 S_DEPARTMENT_INFO.id';
