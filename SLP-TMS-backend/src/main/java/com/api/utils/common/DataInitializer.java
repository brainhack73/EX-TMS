package com.api.utils.common;
import com.api.biz.entity.Tpa040m;
import com.api.biz.entity.Tpa040mId;
import com.api.biz.entity.Tpa050m;
import com.api.biz.entity.Tpa050mId;
import com.api.biz.repository.Tpa040mRepository;
import com.api.biz.repository.Tpa050mRepository;
import com.api.framework.entity.*;
import com.api.framework.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements ApplicationRunner {

    private final FwProgramInfoRepository programInfoRepository;
    private final FwMenuRepository menuRepository;
    private final Tpa040mRepository tpa040mRepository;
    private final FwRoleGroupRepository fwRoleGroupRepository;
    private final FwMenuRoleRepository fwMenuRoleRepository;
    private final FwRoleMenuRepository fwRoleMenuRepository;
    private final FwUserRepository fwUserRepository;
    private final Tpa050mRepository tpa050mRepository;
    private final FwUserRoleRepository fwUserRoleRepository;

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        initProgramInfo();
        initMenu();
        initTpa040m();
        initRoleGroup();
        initMenuRole();
        initRoleMenu();
        initUser();
        initTpa050m();
        initUserRole();
    }

    private void initTpa040m() {
        Tpa040mId id = new Tpa040mId();
        id.setHouseCd("100");
        id.setComId("C100");

        if (!tpa040mRepository.existsById(id)) {
            Instant now = Instant.now();

            Tpa040m company = new Tpa040m();
            company.setId(id);
            company.setComNm("물류협의회");
            company.setComRegNo("4808101316");
            company.setRepTelNo("0316671888");
            company.setRepEmail("abc@gmail.com");
            company.setZipCd("12345");
            company.setBsAddr("....");
            company.setDtAddr(".....");
            company.setAprvdDttm(Instant.now()); // 기존 승인일 그대로
            company.setPayBgnDt(null);
            company.setRmrks(null);
            company.setDelYn("N");
            company.setFrstUsrId("system"); // 초기화 데이터는 system 계정 권장
            company.setFrstRgstDttm(now);

            tpa040mRepository.save(company);
        }
    }


    private void initProgramInfo() {
        LocalDateTime now = LocalDateTime.now();
        List<FwProgramInfo> programs = new ArrayList<>();

        programs.add(createProgram("90002", "프로그램 관리", "/system/PROGRAM_MGT", "프로그램 관리 페이지", now));
        programs.add(createProgram("90003", "권한 관리", "/system/ROLE_MGT", "권한 관리 페이지", now));
        programs.add(createProgram("90004", "권한별 메뉴 관리", "/system/ROLE_MENU_MGT", "권한별 메뉴 관리 페이지", now));
        programs.add(createProgram("90005", "사용자별 권한 관리", "/system/USER_ROLE_MGT", "사용자별 권한 관리 페이지", now));
        programs.add(createProgram("90006", "게시판 관리", "/system/BOARD_MGT", "게시판 관리 페이지", now));
        programs.add(createProgram("200002", "용접 결과조회", "/welding/WELDING_RESULTS_MGT", "용접결과를 조회 한다.", now));
        programs.add(createProgram("200003", "용접 품질 판정", "/welding/WELDING_QM_MGT", "로봇 용접의 품질을 판정", now));
        programs.add(createProgram("200004", "용접사 관리", "/welding/WELDER_MGT", "용접 인력을 관리하는 화면", now));
        programs.add(createProgram("100001", "프로젝트 관리", "/project/PROJECT_MGT", "프로젝트 관리 화면", now));
        programs.add(createProgram("90007", "업체 목록조회", "/system/COMPANY_MGT", "시스템에 등록된 업체 정보를 조회한다.", now));
        programs.add(createProgram("90009", "업체 정보 관리", "/system/COMPANY_APPR_MGT", "관리자가 시스템 운영에 필요한 업체를 등록 관리하는 화면", now));
        programs.add(createProgram("90010", "업체 직원 관리", "/system/COMPANY_MEMBER_MGT", "업체 관리자가 해당업체에 소속된 직원을 관리하는 기능", now));
        programs.add(createProgram("90011", "System Configuration", "/system/SYSTEM_CONFIG_MGT", "프로세스 기본설정 관리", now));
        programs.add(createProgram("90012", "회원정보", "/system/USER_INFO", "회원정보를 수정하는 화면", now));
        programs.add(createProgram("9008", "공통코드관리", "/system/COMMCODE_MGT", "시스템에 사용하는 코드를 관리하는 화면", now));



        // 중복 방지 (이미 존재하는 prg_cd는 건너뜀)
        programs.stream()
                .filter(p -> !programInfoRepository.existsById(p.getPrgCd()))
                .forEach(programInfoRepository::save);
    }

    private FwProgramInfo createProgram(String code, String name, String url, String desc, LocalDateTime now) {
        Instant instant = Instant.now();
        FwProgramInfo p = new FwProgramInfo();
        p.setPrgCd(code);
        p.setPrgNm(name);
        p.setPrgUrl(url);
        p.setPrgDesc(desc);
        p.setIsUse("Y");
        p.setFrstRgstDttm(instant);
        p.setFrstUsrId("system");
        p.setHouseCd("100");
        return p;
    }

    private void initMenu() {
        Instant now = Instant.now();
        List<FwMenu> menus = new ArrayList<>();
        // 1 Level
        menus.add(createMenu("SYS001", 99, 1, "시스템 설정", "", null, "System Settings", now));

        // 2 Level
        menus.add(createMenu("SYS00101", 10, 2, "시스템", "SYS001", null, "System", now));
        menus.add(createMenu("SYS00102", 9, 2, "게시판 관리", "SYS001", "", "Board Management", now));
        menus.add(createMenu("SYS00103", 3, 2, "권한관리", "SYS001", "", "Authority Management", now));
        menus.add(createMenu("SYS00105", 5, 2, "업체관리", "SYS001", "", "Company Management", now));
        menus.add(createMenu("SYS00106", 4, 2, "공통코드관리", "SYS001", "", "Common Code Management", now));
        menus.add(createMenu("SYS00107", 2, 2, "회원관리", "SYS001", "", "Member Management", now));

        // 3 Level
        menus.add(createMenu("SYS0010101", 9, 3, "프로그램 관리", "SYS00101", "90002", "Program Management", now));
        menus.add(createMenu("SYS0010109", 10, 3, "System Configuration", "SYS00101", "90011", "System Configuration", now));
        menus.add(createMenu("SYS0010105", 5, 3, "게시판 관리", "SYS00102", "90006", "Board Management", now));
        menus.add(createMenu("SYS0010102", 3, 3, "권한 관리", "SYS00103", "90003", "Authority Management", now));
        menus.add(createMenu("SYS0010103", 4, 3, "사용자별 권한 관리", "SYS00103", "90005", "User Permissions Management", now));
        menus.add(createMenu("SYS0010110", 2, 3, "권한별 메뉴 관리", "SYS00103", "90004", "Role-based Menu Management", now));
        menus.add(createMenu("SYS0010106", 6, 3, "업체 목록조회", "SYS00105", "90007", "Company List", now));
        menus.add(createMenu("SYS0010107", 7, 3, "업체 정보 관리", "SYS00105", "90009", "Company Info Management", now));
        menus.add(createMenu("SYS0010108", 8, 3, "업체 직원 관리", "SYS00105", "90010", "Company Staff Management", now));
        menus.add(createMenu("SYS0010104", 5, 3, "공통코드 관리", "SYS00106", "9008", "Common Code Management", now));
        menus.add(createMenu("SYS0010701", 1, 3, "회원정보수정", "SYS00107", "90012", "Edit Member Information", now));


        // 중복 방지: 같은 code가 존재하는지 확인 (uid 자동 생성이므로 code 기준으로 중복 방지)
        menus.stream()
                .filter(m -> !menuRepository.existsByCode(m.getCode()))
                .forEach(menuRepository::save);
    }

    private FwMenu createMenu(String code, Integer sortNo, Integer level,
                              String title, String pCode, String prgCd, String enTitle, Instant now) {
        FwMenu m = new FwMenu();
        m.setCode(code);
        m.setSortNo(sortNo);
        m.setLevel(level);
        m.setTitle(title);
        m.setIsActive(1);
        m.setIcon("");
        m.setPCode(pCode);
        m.setHouseCd("100");
        m.setFrstRgstDttm(now);
        m.setFrstUsrId("system");
        m.setPrgCd(prgCd);
        m.setEnTitle(enTitle);
        return m;
    }

    private void initRoleGroup() {
        if (!fwRoleGroupRepository.existsById(1L)) {
            FwRoleGroup adminRole = new FwRoleGroup();
            adminRole.setId(1L);
            adminRole.setRoleName("ADMIN");
            adminRole.setDescription("관리자");
            adminRole.setHouseCd("100");
            adminRole.setFrstRgstDttm(Instant.now());
            adminRole.setFrstUsrId("system");
            fwRoleGroupRepository.save(adminRole);
        }

        if (!fwRoleGroupRepository.existsById(99L)) {
            FwRoleGroup guestRole = new FwRoleGroup();
            guestRole.setId(99L);
            guestRole.setRoleName("GUEST");
            guestRole.setDescription("기본권한");
            guestRole.setHouseCd("100");
            guestRole.setFrstRgstDttm(Instant.now());
            guestRole.setFrstUsrId("system");
            fwRoleGroupRepository.save(guestRole);
        }
    }

    private void initMenuRole() {
        Instant now = Instant.now();
        String systemUser = "system";

        List<FwMenuRole> roles = new ArrayList<>();

        roles.add(createMenuRole("SYS0010101", 1, now, systemUser));
        roles.add(createMenuRole("SYS0010102", 1, now, systemUser));
        roles.add(createMenuRole("SYS0010110", 1, now, systemUser));
        roles.add(createMenuRole("SYS0010103", 1, now, systemUser));
        roles.add(createMenuRole("SYS0010105", 1, now, systemUser));
        roles.add(createMenuRole("SYS0010106", 1, now, systemUser));
        roles.add(createMenuRole("SYS0010107", 1, now, systemUser));
        roles.add(createMenuRole("SYS0010108", 1, now, systemUser));
        roles.add(createMenuRole("SYS0010109", 1, now, systemUser));
        roles.add(createMenuRole("SYS0010701", 1, now, systemUser));

        roles.add(createMenuRole("SYS001", 1, now, systemUser));
        roles.add(createMenuRole("SYS00101", 1, now, systemUser));
        roles.add(createMenuRole("SYS00101", 1, now, systemUser)); // 시스템
        roles.add(createMenuRole("SYS00102", 1, now, systemUser)); // 게시판 관리
        roles.add(createMenuRole("SYS00103", 1, now, systemUser)); // 권한관리
        roles.add(createMenuRole("SYS00105", 1, now, systemUser)); // 업체관리
        roles.add(createMenuRole("SYS00106", 1, now, systemUser)); // 공통코드관리
        roles.add(createMenuRole("SYS00107", 1, now, systemUser)); // 회원관리

        roles.stream()
                .filter(r -> !fwMenuRoleRepository.existsByMenuCodeAndRoleId(r.getMenuCode(), r.getRoleId()))
                .forEach(fwMenuRoleRepository::save);
    }

    private FwMenuRole createMenuRole(String menuCode, int roleId, Instant now, String user) {
        FwMenuRole role = new FwMenuRole();
        role.setMenuCode(menuCode);
        role.setRoleId(roleId);
        role.setFrstRgstDttm(now);
        role.setFrstUsrId(user);
        role.setLstChgDttm(now);
        role.setLstChgUsrId(user);
        role.setIsActive("Y");
        role.setHouseCd("100");
        return role;
    }

    private void initRoleMenu() {
        List<FwRoleMenu> menus = new ArrayList<>();

        // main
        if (!fwRoleMenuRepository.existsByRoleIdAndMenuId(1L, null)) {
            FwRoleMenu main = createRoleMenu("main", 1L, null, 99, 1, "SYSTEM", 1, null, null);
            fwRoleMenuRepository.save(main);

            // sub
            FwRoleMenu sub = createRoleMenu("sub", 1L, null, 1, 2, "시스템 설정", 1, "mdi-cog-outline", main.getUid());
            fwRoleMenuRepository.save(sub);

            // item
            // item
            menus.add(createRoleMenu("item", 1L, "90002", 2, 3, "프로그램 관리", 1, "", sub.getUid()));
            menus.add(createRoleMenu("item", 1L, "90003", 3, 3, "권한 관리", 1, "", sub.getUid()));
            menus.add(createRoleMenu("item", 1L, "90004", 4, 3, "권한별 메뉴 관리", 1, "", sub.getUid()));
            menus.add(createRoleMenu("item", 1L, "90005", 5, 3, "사용자별 권한 관리", 1, "", sub.getUid()));
            menus.add(createRoleMenu("item", 1L, "90006", 6, 3, "게시판 관리", 1, "", sub.getUid()));
            menus.add(createRoleMenu("item", 1L, "90007", 7, 3, "업체 목록조회", 1, "", sub.getUid()));
            menus.add(createRoleMenu("item", 1L, "90008", 8, 3, "공통코드 관리", 1, "", sub.getUid()));
            menus.add(createRoleMenu("item", 1L, "90009", 9, 3, "업체 정보 관리", 1, "", sub.getUid()));
            menus.add(createRoleMenu("item", 1L, "90010", 10, 3, "업체 직원 관리", 1, "", sub.getUid()));
            menus.add(createRoleMenu("item", 1L, "90011", 11, 3, "System Configuration", 1, "", sub.getUid()));
            menus.add(createRoleMenu("item", 1L, "90012", 12, 3, "회원정보", 1, "", sub.getUid()));

        }

        menus.stream()
                .filter(m -> !fwRoleMenuRepository.existsByRoleIdAndMenuId(m.getRoleId(), m.getMenuId()))
                .forEach(fwRoleMenuRepository::save);
    }

    private FwRoleMenu createRoleMenu(String level, Long roleId, String menuId, Integer order, Integer depth,
                                      String title, Integer active, String icon, Long pUid) {
        FwRoleMenu menu = new FwRoleMenu();
        menu.setMenuLevel(level);
        menu.setRoleId(roleId);
        menu.setMenuId(menuId);
        menu.setMenuOrder(order);
        menu.setLevel(depth);
        menu.setMenuTitle(title);
        menu.setIsActive(active);
        menu.setIcon(icon);
        menu.setParentUid(pUid);
        menu.setHouseCd("100");
        menu.setComCd("C100");
        return menu;
    }

    private void initUser() {
        if (!fwUserRepository.existsByUserId("admin")) {
            FwUser user = new FwUser();
            user.setUserId("admin");
            user.setPwd("WZRHGrsBESr8wYFZ9sx0tPURuZgG2lmzyvWpwXPKz8U="); // 이미 암호화된 값
            user.setIsWelder("N");
            user.setHouseCd("100");
            user.setFrstRgstDttm(Instant.now());
            user.setFrstUsrId("system"); // 등록자는 system으로 통일
            fwUserRepository.save(user);
        }
    }


    private void initTpa050m() {
        Tpa050mId id = new Tpa050mId();
        id.setHouseCd("100");
        id.setUsrId("admin");

        if (!tpa050mRepository.existsById(id)) {
            Tpa050m user = new Tpa050m();
            user.setId(id);
            user.setComId("C100");
            user.setUsrPw("WZRHGrsBESr8wYFZ9sx0tPURuZgG2lmzyvWpwXPKz8U="); // 12345
            user.setUsrNm("admin");
            user.setUsrEmail("slp@test.com");
            user.setUsrTelNo("");
            user.setUsrHhpNo("01000000000");
            user.setAdmYn("Y");
            user.setUsrStCd("02");
            user.setDelYn("N");
            user.setFrstUsrId("system");
            user.setFrstRgstDttm(Instant.now());
            tpa050mRepository.save(user);
        }
    }


    private void initUserRole() {
        if (!fwUserRoleRepository.existsById(2L)) {
            FwUserRole userRole = new FwUserRole();
            //1번사용자 "관리자" 에게 권한 부여
            userRole.setUserUid(1L);   // INSERT INTO ... VALUES(2, 1, 1, '100') → user_uid=1
            userRole.setRoleId(1L);
            userRole.setHouseCd("100");

            fwUserRoleRepository.save(userRole);
        }
    }




}
