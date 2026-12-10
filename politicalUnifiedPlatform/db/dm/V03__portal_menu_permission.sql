-- =============================================================
-- V03__portal_menu_permission.sql
-- 模块：A1+A2 门户管理（菜单与权限点初始化）
-- 内容：系统管理下新增 2 个菜单入口 + 对应按钮权限点
-- 说明：
--   1) 菜单挂载父级按名称“系统管理”定位；若实际父菜单名称不同，
--      先执行: SELECT id,name,pid,type FROM s_menu_info WHERE type='00';
--      再手工调整下方子查询中的名称条件
--   2) 权限点 type 沿用现有权限表约定（按钮类一般为 '01'，
--      执行前可用 SELECT DISTINCT type FROM s_permission_info 核对）
--   3) 插入均做存在性判断，可重复执行；菜单授权/权限授权在既有授权页配置
-- 数据库：达梦 DM8；执行前需确认
-- =============================================================

-- ---------- 1. 菜单（type=00） ----------
-- 1.1 组织机构管理
INSERT INTO s_menu_info (name, path, icon, pid, sorted, type, describe)
SELECT '组织机构管理', '/iot/redirect/deptInfo', 'el-icon-office-building',
       (SELECT MIN(id) FROM s_menu_info WHERE name = '系统管理' AND type = '00'),
       '15', '00', '维护组织机构树与组织信息'
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM s_menu_info WHERE path = '/iot/redirect/deptInfo');

-- 1.2 人员档案
INSERT INTO s_menu_info (name, path, icon, pid, sorted, type, describe)
SELECT '人员档案', '/iot/redirect/personArchiveInfo', 'el-icon-postcard',
       (SELECT MIN(id) FROM s_menu_info WHERE name = '系统管理' AND type = '00'),
       '16', '00', '维护人员档案并与登录账号关联'
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM s_menu_info WHERE path = '/iot/redirect/personArchiveInfo');

-- ---------- 2. 权限点（按钮类） ----------
-- 2.1 组织机构管理
INSERT INTO s_permission_info (name, code, type)
SELECT '组织机构-查询', 'portal:dept:query', '01' FROM dual
WHERE NOT EXISTS (SELECT 1 FROM s_permission_info WHERE code = 'portal:dept:query');

INSERT INTO s_permission_info (name, code, type)
SELECT '组织机构-新增', 'portal:dept:add', '01' FROM dual
WHERE NOT EXISTS (SELECT 1 FROM s_permission_info WHERE code = 'portal:dept:add');

INSERT INTO s_permission_info (name, code, type)
SELECT '组织机构-编辑', 'portal:dept:edit', '01' FROM dual
WHERE NOT EXISTS (SELECT 1 FROM s_permission_info WHERE code = 'portal:dept:edit');

INSERT INTO s_permission_info (name, code, type)
SELECT '组织机构-删除', 'portal:dept:delete', '01' FROM dual
WHERE NOT EXISTS (SELECT 1 FROM s_permission_info WHERE code = 'portal:dept:delete');

-- 2.2 人员档案
INSERT INTO s_permission_info (name, code, type)
SELECT '人员档案-查询', 'portal:person:query', '01' FROM dual
WHERE NOT EXISTS (SELECT 1 FROM s_permission_info WHERE code = 'portal:person:query');

INSERT INTO s_permission_info (name, code, type)
SELECT '人员档案-新增', 'portal:person:add', '01' FROM dual
WHERE NOT EXISTS (SELECT 1 FROM s_permission_info WHERE code = 'portal:person:add');

INSERT INTO s_permission_info (name, code, type)
SELECT '人员档案-编辑', 'portal:person:edit', '01' FROM dual
WHERE NOT EXISTS (SELECT 1 FROM s_permission_info WHERE code = 'portal:person:edit');

INSERT INTO s_permission_info (name, code, type)
SELECT '人员档案-删除', 'portal:person:delete', '01' FROM dual
WHERE NOT EXISTS (SELECT 1 FROM s_permission_info WHERE code = 'portal:person:delete');

-- 2.3 账号管理增强（批量/关联/归档）
INSERT INTO s_permission_info (name, code, type)
SELECT '账号-关联人员', 'portal:user:link', '01' FROM dual
WHERE NOT EXISTS (SELECT 1 FROM s_permission_info WHERE code = 'portal:user:link');

INSERT INTO s_permission_info (name, code, type)
SELECT '账号-批量操作', 'portal:user:batch', '01' FROM dual
WHERE NOT EXISTS (SELECT 1 FROM s_permission_info WHERE code = 'portal:user:batch');

INSERT INTO s_permission_info (name, code, type)
SELECT '账号-归档恢复', 'portal:user:archive', '01' FROM dual
WHERE NOT EXISTS (SELECT 1 FROM s_permission_info WHERE code = 'portal:user:archive');

-- 2.4 角色数据范围（A2）
INSERT INTO s_permission_info (name, code, type)
SELECT '角色-数据范围配置', 'portal:role:dataScope', '01' FROM dual
WHERE NOT EXISTS (SELECT 1 FROM s_permission_info WHERE code = 'portal:role:dataScope');

COMMIT;
