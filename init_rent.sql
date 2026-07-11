-- 启用租户
UPDATE system_tenant SET status = 0 WHERE id = 1;

-- 创建房东角色
INSERT INTO system_role (name, code, sort, data_scope, data_scope_dept_ids, status, type, remark, creator, create_time, updater, update_time, deleted, tenant_id)
VALUES ('房东', 'landlord', 100, 1, '', 0, 2, '房东角色', 'admin', NOW(), 'admin', NOW(), 0, 1);

-- 创建租客角色
INSERT INTO system_role (name, code, sort, data_scope, data_scope_dept_ids, status, type, remark, creator, create_time, updater, update_time, deleted, tenant_id)
VALUES ('租客', 'tenant', 101, 1, '', 0, 2, '租客角色', 'admin', NOW(), 'admin', NOW(), 0, 1);

SET @landlord_role_id = (SELECT id FROM system_role WHERE code = 'landlord' AND deleted = 0 LIMIT 1);
SET @tenant_role_id = (SELECT id FROM system_role WHERE code = 'tenant' AND deleted = 0 LIMIT 1);

-- 创建租房管理父菜单（system_menu 没有 tenant_id 列）
INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES ('租房管理', '', 1, 100, 0, '/rent', 'house', NULL, NULL, 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), 0);
SET @rent_parent_id = (SELECT id FROM system_menu WHERE name = '租房管理' AND deleted = 0 LIMIT 1);

-- 房东中心
INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES ('房东中心', '', 1, 1, @rent_parent_id, 'landlord', 'peoples', NULL, NULL, 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), 0);
SET @landlord_menu_id = (SELECT id FROM system_menu WHERE name = '房东中心' AND parent_id = @rent_parent_id AND deleted = 0 LIMIT 1);

INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES ('房源管理', 'rent:landlord:house:list', 2, 1, @landlord_menu_id, 'house', 'building', 'rent/landlord/house/index', 'RentLandlordHouse', 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), 0);

INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES ('申请管理', 'rent:landlord:application:list', 2, 2, @landlord_menu_id, 'application', 'message', 'rent/landlord/application/index', 'RentLandlordApplication', 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), 0);

-- 租客中心
INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES ('租客中心', '', 1, 2, @rent_parent_id, 'tenant', 'user', NULL, NULL, 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), 0);
SET @tenant_menu_id = (SELECT id FROM system_menu WHERE name = '租客中心' AND parent_id = @rent_parent_id AND deleted = 0 LIMIT 1);

INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES ('浏览房源', 'rent:tenant:house:list', 2, 1, @tenant_menu_id, 'house', 'search', 'rent/tenant/house/index', 'RentTenantHouse', 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), 0);

INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES ('我的申请', 'rent:tenant:application:list', 2, 2, @tenant_menu_id, 'application', 'edit', 'rent/tenant/application/index', 'RentTenantApplication', 0, 1, 1, 1, 'admin', NOW(), 'admin', NOW(), 0);

-- 给房东角色分配菜单权限
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id)
SELECT @landlord_role_id, id, 'admin', NOW(), 'admin', NOW(), 0, 1
FROM system_menu WHERE id = @rent_parent_id OR parent_id = @rent_parent_id OR parent_id = @landlord_menu_id;

-- 给租客角色分配菜单权限
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id)
SELECT @tenant_role_id, id, 'admin', NOW(), 'admin', NOW(), 0, 1
FROM system_menu WHERE id = @rent_parent_id OR id = @tenant_menu_id OR parent_id = @tenant_menu_id;

-- 创建房东用户（密码: admin123）
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, deleted, tenant_id)
VALUES ('landlord', '$2a$04$.vd8nPeLwxt6hnSzmAoAyul8BOLX7Cib6QhcxRe30rfvrIPQHH1OG', '房东测试', '房东账号', 103, '[4]', 'landlord@test.com', '13800138001', 1, '', 0, '', NULL, 'admin', NOW(), 'admin', NOW(), 0, 1);
SET @landlord_user_id = (SELECT id FROM system_users WHERE username = 'landlord' AND deleted = 0 LIMIT 1);
INSERT INTO system_user_role (user_id, role_id, creator, create_time, updater, update_time, deleted, tenant_id)
VALUES (@landlord_user_id, @landlord_role_id, 'admin', NOW(), 'admin', NOW(), 0, 1);

-- 创建租客用户（密码: admin123）
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, deleted, tenant_id)
VALUES ('tenant', '$2a$04$.vd8nPeLwxt6hnSzmAoAyul8BOLX7Cib6QhcxRe30rfvrIPQHH1OG', '租客测试', '租客账号', 103, '[4]', 'tenant@test.com', '13800138002', 1, '', 0, '', NULL, 'admin', NOW(), 'admin', NOW(), 0, 1);
SET @tenant_user_id = (SELECT id FROM system_users WHERE username = 'tenant' AND deleted = 0 LIMIT 1);
INSERT INTO system_user_role (user_id, role_id, creator, create_time, updater, update_time, deleted, tenant_id)
VALUES (@tenant_user_id, @tenant_role_id, 'admin', NOW(), 'admin', NOW(), 0, 1);

SELECT '初始化完成!' as result;
