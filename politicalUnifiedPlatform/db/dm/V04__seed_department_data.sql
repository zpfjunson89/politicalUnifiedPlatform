-- =============================================================================
-- V04__seed_department_data.sql
-- 组织机构演示数据种子（幂等，可重复执行）
-- 说明：S_DEPARTMENT_INFO 的根节点约定 parent_id = '-1'（见 CommonlyUsedUtils.createDeptTree）
-- 结构：区委政法委（7 个内设机构/直属单位）+ 4 个区级协同单位 + 5 个街道（各含街道综治中心）
-- 执行：手工或由 SQL 执行器按分号逐条执行，末尾统一 COMMIT
-- =============================================================================

-- ---------- 根：区委政法委 ----------
INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D1001', '-1', '区委政法委', 'ZFW', '政法委', NULL, 10, '1', 1, 0, SYSDATE, '区级'
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D1001');

-- ---------- 区委政法委内设机构与直属单位 ----------
INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D1010', 'D1001', '办公室', 'ZFW-BGS', '内设科室', NULL, 10, '1', 0, 0, SYSDATE, NULL
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D1010');

INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D1011', 'D1001', '政治部', 'ZFW-ZZB', '内设科室', NULL, 20, '1', 0, 0, SYSDATE, NULL
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D1011');

INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D1012', 'D1001', '维稳指导室', 'ZFW-WWZDS', '内设科室', NULL, 30, '1', 0, 0, SYSDATE, NULL
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D1012');

INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D1013', 'D1001', '综治督导室', 'ZFW-ZZDDS', '内设科室', NULL, 40, '1', 0, 0, SYSDATE, NULL
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D1013');

INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D1014', 'D1001', '执法监督室', 'ZFW-ZFJDS', '内设科室', NULL, 50, '1', 0, 0, SYSDATE, NULL
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D1014');

INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D1015', 'D1001', '宣传教育室', 'ZFW-XCJYS', '内设科室', NULL, 60, '1', 0, 0, SYSDATE, NULL
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D1015');

INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D1016', 'D1001', '区综治中心', 'QZZZX', '综治中心', NULL, 70, '1', 0, 0, SYSDATE, '区级综治中心'
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D1016');

-- ---------- 区级协同单位 ----------
INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D2001', '-1', '区城运中心', 'QCYZX', '城运中心', NULL, 20, '1', 0, 0, SYSDATE, '协同单位'
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D2001');

INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D2002', '-1', '区应急管理局', 'QYJGLJ', '应急管理局', NULL, 30, '1', 0, 0, SYSDATE, '协同单位'
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D2002');

INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D2003', '-1', '区水务中心', 'QSWZX', '水务中心', NULL, 40, '1', 0, 0, SYSDATE, '协同单位'
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D2003');

INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D2004', '-1', '区堤防处', 'QDFC', '堤防处', NULL, 50, '1', 0, 0, SYSDATE, '协同单位'
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D2004');

-- ---------- 5 个街道 ----------
INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D3001', '-1', '东城街道', 'DCJD', '街道', NULL, 60, '1', 1, 0, SYSDATE, NULL
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D3001');

INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D3002', '-1', '西城街道', 'XCJD', '街道', NULL, 70, '1', 1, 0, SYSDATE, NULL
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D3002');

INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D3003', '-1', '南城街道', 'NCJD', '街道', NULL, 80, '1', 1, 0, SYSDATE, NULL
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D3003');

INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D3004', '-1', '北城街道', 'BCJD', '街道', NULL, 90, '1', 1, 0, SYSDATE, NULL
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D3004');

INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D3005', '-1', '新城街道', 'XCXJD', '街道', NULL, 100, '1', 1, 0, SYSDATE, NULL
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D3005');

-- ---------- 街道综治中心（演示三级组织树与“本部门及子部门”数据范围） ----------
INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D3011', 'D3001', '东城街道综治中心', 'DCJD-ZZZX', '综治中心', NULL, 10, '1', 0, 0, SYSDATE, NULL
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D3011');

INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D3012', 'D3002', '西城街道综治中心', 'XCJD-ZZZX', '综治中心', NULL, 10, '1', 0, 0, SYSDATE, NULL
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D3012');

INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D3013', 'D3003', '南城街道综治中心', 'NCJD-ZZZX', '综治中心', NULL, 10, '1', 0, 0, SYSDATE, NULL
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D3013');

INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D3014', 'D3004', '北城街道综治中心', 'BCJD-ZZZX', '综治中心', NULL, 10, '1', 0, 0, SYSDATE, NULL
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D3014');

INSERT INTO S_DEPARTMENT_INFO (id, parent_id, name, code, dept_type, manager_id, sort_order, status, has_child, is_deleted, create_time, remark)
SELECT 'D3015', 'D3005', '新城街道综治中心', 'XCXJD-ZZZX', '综治中心', NULL, 10, '1', 0, 0, SYSDATE, NULL
FROM dual WHERE NOT EXISTS (SELECT 1 FROM S_DEPARTMENT_INFO WHERE id = 'D3015');

COMMIT;
