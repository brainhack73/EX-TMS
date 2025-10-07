package com.api.framework.controller;

import com.api.biz.entity.Tpa010m;
import com.api.biz.entity.Tpa050m;
import com.api.biz.entity.Tpa050mId;
import com.api.dto.InitDTO;
import com.api.dto.Message;
import com.api.dto.StatusEnum;
import com.api.framework.entity.*;
import com.api.framework.service.*;
import com.api.utils.mybatis.aliases.CHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/com")
public class CommonController {

    @Autowired
    UserService userService;

    @Autowired
    UserRoleService userRoleService;

    @Autowired
    RoleMenuService roleMenuService;

    @Autowired
    RoleService roleService;

    @Autowired
    BoardMgtService boardMgtService;

    @Autowired
    MenuRoleService menuRoleService;

    @Autowired
    BoardService boardService;

    @Autowired
    CompanyService companyService;


    Logger logger = LoggerFactory.getLogger(CommonController.class);


    @PostMapping("/init")
    public ResponseEntity<Object> init2(Authentication auth) {
        //*
        // 메뉴 정보
        // 권한 정보
        // 사이트 정보
        // */
        String userId = auth.getName();

        //사용자 조회
        FwUser user = userService.findByUserId(userId);
        Tpa050mId tpa050mId = new Tpa050mId();
        tpa050mId.setUsrId(userId);
        tpa050mId.setHouseCd(user.getHouseCd());
        Tpa050m tpa050m = userService.getTpa050m(tpa050mId);

        tpa050mId = tpa050m.getId();
        String HOUSE_CD = tpa050mId.getHouseCd();
        //String COM_CD = tpa050mId.getComId();
        String COM_CD = "SLP01"; // 글로벌 변수로 변경 예정

        Tpa010m tpa010m = userService.getTpa010m(tpa050mId);
        String HOUSE_DESC = tpa010m.getHouseDsc();

        //사용자 권한 조회
        List<FwUserRole> fwUserRoleList = userRoleService.findByUserUid(user.getId(), HOUSE_CD);
        StringJoiner roles = new StringJoiner(",");

        // Map 리스트로 변환
        List<Map<String, Object>> roleMapList = fwUserRoleList.stream()
        .map(role -> {
            Map<String, Object> map = new HashMap<>();
            map.put("roleId", String.valueOf(role.getRoleId()));

            return map;
        })
        .collect(Collectors.toList());

        // 파라미터로 넘기기
        HashMap<String, Object> paramMap = new HashMap<String, Object>();
        paramMap.put("roleIds", roleMapList);
        paramMap.put("houseCd", HOUSE_CD);
        paramMap.put("houseDesc", HOUSE_DESC);
        paramMap.put("comCd", COM_CD);
        List<CHashMap> menus = menuRoleService.getMenu(paramMap);

        for (FwUserRole fwUserRole : fwUserRoleList) {
            Optional<FwRoleGroup> fwRoleGroups = roleService.findByRoleId(fwUserRole.getRoleId(), HOUSE_CD);
            fwRoleGroups.ifPresent(fwRoleGroup -> roles.add(fwRoleGroup.getRoleName()));
        }

        String rolesStr = roles.toString();

//        List<FwRoleMenu> menus2 = new ArrayList<>();
//        for (FwUserRole role : fwUserRoleList) {
//            List<FwRoleMenu>  menuList = roleMenuService.menuWithPrgInfo(role.getRoleId(), HOUSE_CD);
//            menus2.addAll(menuList);
//        }

        //공통 게시판 메뉴화
        List<FwBoardMgt> boardList = boardMgtService.getList(HOUSE_CD, COM_CD);


        List<CHashMap> noticeList = boardService.getNoticeList(paramMap);

        //공통게시판중 공지사항 게시판의 게시글이 있는지 확인

        InitDTO initDTO = new InitDTO();
        initDTO.setUserId(userId);
        initDTO.setSiteId(user.getSiteId());
        initDTO.setMenus(menus);
        initDTO.setRole(rolesStr);
        initDTO.setUserName(tpa050m.getUsrNm());
        initDTO.setBoard(boardList);
        initDTO.setHouseCd(HOUSE_CD);
        initDTO.setHouseDesc(HOUSE_DESC);
        initDTO.setComCd(COM_CD);
        initDTO.setNoticeList(noticeList);

        Message message = new Message();
        message.setStatus(StatusEnum.OK);
        message.setData(initDTO);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }


    @GetMapping("/company")
    public ResponseEntity<Object> getCompany() {

        Message message = new Message();
        message.setStatus(StatusEnum.OK);
        message.setData(companyService.getCompany());

        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

}
