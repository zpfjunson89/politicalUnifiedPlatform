-- =============================================================
-- V01_1__migrate_user_to_person.sql（可选迁移，按需执行）
-- 模块：A1 组织与人员管理
-- 内容：为存量 S_USER_INFO 账号批量生成人员档案并回填 person_id
-- 约定：人员编号 person_no = 'U' || 账号ID，可重复执行（幂等）
-- 注意：mobile/email 在账号表中为加密串，迁移后请在人员档案中重新维护
-- =============================================================

-- 1. 为尚未生成档案的账号创建人员记录
INSERT INTO s_person_info (person_no, name, gender, org_id, position, person_type, status, sort_order, is_deleted, create_time)
SELECT 'U' || u.id,
       u.user_name,
       u.gender,
       CAST(u.department_id AS VARCHAR(64)),
       u.position,
       '1',
       CASE WHEN u.status = '1' THEN '1' ELSE '0' END,
       0,
       0,
       CURRENT_TIMESTAMP
FROM S_USER_INFO u
WHERE NOT EXISTS (
    SELECT 1 FROM s_person_info p WHERE p.person_no = 'U' || u.id
);

-- 2. 回填账号的 person_id
UPDATE S_USER_INFO u
SET person_id = (
    SELECT p.id FROM s_person_info p WHERE p.person_no = 'U' || u.id
)
WHERE u.person_id IS NULL
  AND EXISTS (
    SELECT 1 FROM s_person_info p WHERE p.person_no = 'U' || u.id
);

COMMIT;
