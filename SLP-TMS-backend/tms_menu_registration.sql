-- TMS 메뉴 등록 SQL
-- fw_menu 테이블에 TMS 관련 메뉴들을 등록합니다.

-- 1. TMS 메인 메뉴 (레벨 1)
INSERT INTO fw_menu (menu_code, p_code, title, en_title, level, sort_no, is_active, prg_url, remark, frst_rgst_dttm, frst_rgst_user_id, last_updt_dttm, last_updt_user_id)
VALUES ('TMS', '', '운송관리', 'Transportation Management', 1, 4, 'Y', '', 'TMS 운송관리 시스템', NOW(), 'admin', NOW(), 'admin');

-- 2. TMS 서브 메뉴들 (레벨 2)
-- 2.1 기본정보관리
INSERT INTO fw_menu (menu_code, p_code, title, en_title, level, sort_no, is_active, prg_url, remark, frst_rgst_dttm, frst_rgst_user_id, last_updt_dttm, last_updt_user_id)
VALUES ('TMS_BASIC', 'TMS', '기본정보관리', 'Basic Information Management', 2, 1, 'Y', '', '운송사, 거래처, 차량 등 기본정보 관리', NOW(), 'admin', NOW(), 'admin');

-- 2.2 주문배차관리
INSERT INTO fw_menu (menu_code, p_code, title, en_title, level, sort_no, is_active, prg_url, remark, frst_rgst_dttm, frst_rgst_user_id, last_updt_dttm, last_updt_user_id)
VALUES ('TMS_ORDER', 'TMS', '주문배차관리', 'Order & Dispatch Management', 2, 2, 'Y', '', '주문 및 배차 관리', NOW(), 'admin', NOW(), 'admin');

-- 2.3 비상상황관리
INSERT INTO fw_menu (menu_code, p_code, title, en_title, level, sort_no, is_active, prg_url, remark, frst_rgst_dttm, frst_rgst_user_id, last_updt_dttm, last_updt_user_id)
VALUES ('TMS_EMERGENCY', 'TMS', '비상상황관리', 'Emergency Management', 2, 3, 'Y', '', '비상상황 관리', NOW(), 'admin', NOW(), 'admin');

-- 2.4 통계관리
INSERT INTO fw_menu (menu_code, p_code, title, en_title, level, sort_no, is_active, prg_url, remark, frst_rgst_dttm, frst_rgst_user_id, last_updt_dttm, last_updt_user_id)
VALUES ('TMS_STATS', 'TMS', '통계관리', 'Statistics Management', 2, 4, 'Y', '', '운송 통계 관리', NOW(), 'admin', NOW(), 'admin');

-- 3. TMS 프로그램 메뉴들 (레벨 3)
-- 3.1 기본정보관리 하위 메뉴들
INSERT INTO fw_menu (menu_code, p_code, title, en_title, level, sort_no, is_active, prg_url, remark, frst_rgst_dttm, frst_rgst_user_id, last_updt_dttm, last_updt_user_id)
VALUES ('TMS_CARRIER', 'TMS_BASIC', '운송사관리', 'Carrier Management', 3, 1, 'Y', '/tms/carrier-management', '운송사 정보 관리', NOW(), 'admin', NOW(), 'admin');

INSERT INTO fw_menu (menu_code, p_code, title, en_title, level, sort_no, is_active, prg_url, remark, frst_rgst_dttm, frst_rgst_user_id, last_updt_dttm, last_updt_user_id)
VALUES ('TMS_CLIENT', 'TMS_BASIC', '거래처관리', 'Client Management', 3, 2, 'Y', '/tms/client-management', '거래처 정보 관리', NOW(), 'admin', NOW(), 'admin');

INSERT INTO fw_menu (menu_code, p_code, title, en_title, level, sort_no, is_active, prg_url, remark, frst_rgst_dttm, frst_rgst_user_id, last_updt_dttm, last_updt_user_id)
VALUES ('TMS_VEHICLE', 'TMS_BASIC', '차량관리', 'Vehicle Management', 3, 3, 'Y', '/tms/vehicle-management', '차량 정보 관리', NOW(), 'admin', NOW(), 'admin');

-- 3.2 주문배차관리 하위 메뉴들
INSERT INTO fw_menu (menu_code, p_code, title, en_title, level, sort_no, is_active, prg_url, remark, frst_rgst_dttm, frst_rgst_user_id, last_updt_dttm, last_updt_user_id)
VALUES ('TMS_ORDER_MGT', 'TMS_ORDER', '주문관리', 'Order Management', 3, 1, 'Y', '/tms/order-management', '주문 정보 관리', NOW(), 'admin', NOW(), 'admin');

INSERT INTO fw_menu (menu_code, p_code, title, en_title, level, sort_no, is_active, prg_url, remark, frst_rgst_dttm, frst_rgst_user_id, last_updt_dttm, last_updt_user_id)
VALUES ('TMS_DISPATCH_MGT', 'TMS_ORDER', '배차관리', 'Dispatch Management', 3, 2, 'Y', '/tms/dispatch-management', '배차 정보 관리', NOW(), 'admin', NOW(), 'admin');

INSERT INTO fw_menu (menu_code, p_code, title, en_title, level, sort_no, is_active, prg_url, remark, frst_rgst_dttm, frst_rgst_user_id, last_updt_dttm, last_updt_user_id)
VALUES ('TMS_ORDER_DISPATCH_DETAIL', 'TMS_ORDER', '주문/배차상세정보', 'Order/Dispatch Detail', 3, 3, 'Y', '/tms/order-dispatch-detail', '주문/배차 상세정보', NOW(), 'admin', NOW(), 'admin');

-- 3.3 비상상황관리 하위 메뉴들
INSERT INTO fw_menu (menu_code, p_code, title, en_title, level, sort_no, is_active, prg_url, remark, frst_rgst_dttm, frst_rgst_user_id, last_updt_dttm, last_updt_user_id)
VALUES ('TMS_EMERGENCY_MGT', 'TMS_EMERGENCY', '비상상황관리', 'Emergency Management', 3, 1, 'Y', '/tms/emergency-management', '비상상황 정보 관리', NOW(), 'admin', NOW(), 'admin');

-- 3.4 통계관리 하위 메뉴들
INSERT INTO fw_menu (menu_code, p_code, title, en_title, level, sort_no, is_active, prg_url, remark, frst_rgst_dttm, frst_rgst_user_id, last_updt_dttm, last_updt_user_id)
VALUES ('TMS_TRANSPORT_STATS', 'TMS_STATS', '운송통계', 'Transportation Statistics', 3, 1, 'Y', '/tms/transportation-statistics', '운송 통계 조회', NOW(), 'admin', NOW(), 'admin');

-- 4. 역할별 메뉴 권한 설정 (fw_role_menu 테이블)
-- 관리자 역할에 모든 TMS 메뉴 권한 부여
INSERT INTO fw_role_menu (role_code, menu_code, is_active, frst_rgst_dttm, frst_rgst_user_id, last_updt_dttm, last_updt_user_id)
SELECT 'ADMIN', menu_code, 'Y', NOW(), 'admin', NOW(), 'admin'
FROM fw_menu 
WHERE menu_code LIKE 'TMS%';

-- 사용자 역할에 TMS 메뉴 권한 부여 (필요시)
INSERT INTO fw_role_menu (role_code, menu_code, is_active, frst_rgst_dttm, frst_rgst_user_id, last_updt_dttm, last_updt_user_id)
SELECT 'USER', menu_code, 'Y', NOW(), 'admin', NOW(), 'admin'
FROM fw_menu 
WHERE menu_code LIKE 'TMS%';

-- 5. 메뉴 등록 확인 쿼리
-- 등록된 TMS 메뉴 확인
SELECT 
    menu_code,
    p_code,
    title,
    en_title,
    level,
    sort_no,
    is_active,
    prg_url
FROM fw_menu 
WHERE menu_code LIKE 'TMS%'
ORDER BY level, sort_no;
