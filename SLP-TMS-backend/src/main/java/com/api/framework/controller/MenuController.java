package com.api.framework.controller;

import com.api.dto.Message;
import com.api.dto.StatusEnum;
import com.api.framework.entity.FwMenu;
import com.api.framework.entity.FwRoleMenu;
import com.api.framework.service.MenuService;
import com.api.framework.service.RoleMenuService;
import com.api.framework.dto.MenuListRequestDto;
import com.api.framework.dto.MenuSaveRequestDto;
import com.api.framework.dto.MenuDeleteRequestDto;
import com.api.framework.dto.MenuSubSaveRequestDto;
import com.api.framework.dto.MenuSubDeleteRequestDto;
import com.api.framework.dto.MenuSubActSaveRequestDto;
import javax.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    RoleMenuService service;

    @Autowired
    MenuService menuService;

    Logger logger = LoggerFactory.getLogger(MenuController.class);

//    @PostMapping("/list")
//    public ResponseEntity<Object> list(@RequestBody FwRoleMenu param) {
//        Message message = new Message();
//        List<FwRoleMenu> list = new ArrayList<>();
//
//        if("main".equals(param.getMenuLevel())) {
//            list = service.list(param.getRoleId(), param.getMenuLevel());
//        }else if(param.getMenuLevel().equals("sub") || param.getMenuLevel().equals("item")) {
//            list = service.listSub(param.getRoleId(), param.getMenuLevel(), param.getParentUid());
//        }else if(param.getMenuLevel().equals("all")) {
//            service.menus(param.getRoleId());
//        }
//
//        message.setStatus(StatusEnum.OK);
//        message.setData(list);
//        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
//    }

    @PostMapping("/list")
    public ResponseEntity<Object> list() {
        Message message = new Message();
        try {
            List<FwMenu> list = menuService.getMenuList();

            message.setStatus(StatusEnum.OK);
            message.setMessage("SUCCESS");
            message.setData(list == null ? new ArrayList<FwMenu>() : list);

            return new ResponseEntity<>(message, HttpStatus.OK);
        } catch (Exception e) {
            // 예외 처리
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage("ERROR");
            message.setData(new ArrayList<>()); // 빈 리스트 반환

            return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/save")
    public ResponseEntity<Object> save(@Valid @RequestBody MenuSaveRequestDto param, Authentication auth) {
        Message message = new Message();
        List<FwMenu> result = menuService.saveMenu(param.getMenus(), auth);

        message.setStatus(StatusEnum.OK);
        message.setData(result);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/delete")
    public ResponseEntity<Object> delete(@Valid @RequestBody MenuDeleteRequestDto param ) {
        Message message = new Message();
        FwMenu entity = new FwMenu();
        entity.setUid(param.getUid());
        menuService.delete(entity);
        message.setStatus(StatusEnum.OK);
        List<FwMenu> list = menuService.getMenuList();
        message.setStatus(StatusEnum.OK);
        message.setData(list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }


    @PostMapping("/sub/save")
    public ResponseEntity<Object> subSave(@Valid @RequestBody MenuSubSaveRequestDto param) {
        Message message = new Message();
        FwRoleMenu entity = new FwRoleMenu();
        entity.setRoleId(param.getRoleId());
        entity.setMenuLevel(param.getMenuLevel());
        entity.setParentUid(param.getParentUid());
        entity.setMenuTitle(param.getMenuTitle());
        entity.setMenuId(param.getMenuId());
        entity.setMenuOrder(param.getMenuOrder());
        entity.setLevel(param.getLevel());
        entity.setIsActive(param.getIsActive());
        entity.setComCd(param.getComCd());
        entity.setHouseCd(param.getHouseCd());
        entity.setIcon(param.getIcon());
        FwRoleMenu result = service.save(entity);

        if(result != null) {
            message.setStatus(StatusEnum.OK);
        } else {
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
        }

        List<FwRoleMenu> list = service.list(param.getRoleId(), param.getMenuLevel());
        message.setStatus(StatusEnum.OK);
        message.setData(list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    
    @PostMapping("/sub/delete")
    public ResponseEntity<Object> subDelete(@Valid @RequestBody MenuSubDeleteRequestDto param) {
        Message message = new Message();
        FwRoleMenu entity = new FwRoleMenu();
        entity.setUid(param.getUid());
        service.delete(entity);
        message.setStatus(StatusEnum.OK);
        List<FwRoleMenu> list = service.list(null, null); // 실제로 필요한 파라미터로 수정 필요
        message.setData(list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/sub/act/save")
    public ResponseEntity<Object> subActSave(@Valid @RequestBody MenuSubActSaveRequestDto param) {
        Message message = new Message();
        FwRoleMenu entity = new FwRoleMenu();
        entity.setUid(param.getUid());
        entity.setIsActive(param.getIsActive());
        service.actSave(entity);
        message.setStatus(StatusEnum.OK);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }



}
