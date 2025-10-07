package com.api.framework.controller;

import com.api.dto.Message;
import com.api.dto.StatusEnum;
import com.api.framework.entity.FwRoleMenu;
import com.api.framework.service.RoleMenuService;
import com.api.framework.dto.RoleMenuListRequestDto;
import com.api.framework.dto.RoleMenuSaveRequestDto;
import com.api.framework.dto.RoleMenuDeleteRequestDto;
import com.api.framework.dto.RoleMenuSubSaveRequestDto;
import com.api.framework.dto.RoleMenuSubDeleteRequestDto;
import com.api.framework.dto.RoleMenuSubActSaveRequestDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/role/menu")
public class RoleMenuController {

    @Autowired
    RoleMenuService service;

    Logger logger = LoggerFactory.getLogger(RoleMenuController.class);

    @PostMapping("/list")
    public ResponseEntity<Object> list(@Valid @RequestBody RoleMenuListRequestDto param) {
        Message message = new Message();
        List<FwRoleMenu> list = new ArrayList<>();

        if("main".equals(param.getMenuLevel())) {
            list = service.list(param.getRoleId(), param.getMenuLevel());
        }else if("sub".equals(param.getMenuLevel()) || "item".equals(param.getMenuLevel())) {
            list = service.listSub(param.getRoleId(), param.getMenuLevel(), param.getParentUid());
        }else if("all".equals(param.getMenuLevel())) {
            service.menus(param.getRoleId());
        }

        message.setStatus(StatusEnum.OK);
        message.setData(list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<Object> save(@Valid @RequestBody RoleMenuSaveRequestDto param) {
        Message message = new Message();
        // DTO -> Entity 변환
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

        List<FwRoleMenu> list = new ArrayList<>();

        if("main".equals(param.getMenuLevel())) {
            list = service.list(param.getRoleId(), param.getMenuLevel());
        }else if("sub".equals(param.getMenuLevel()) || "item".equals(param.getMenuLevel())) {
            list = service.listSub(param.getRoleId(), param.getMenuLevel(), param.getParentUid());
        }

        message.setStatus(StatusEnum.OK);
        message.setData(list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    
    @PostMapping("/delete")
    public ResponseEntity<Object> delete(@Valid @RequestBody RoleMenuDeleteRequestDto param ) {
        Message message = new Message();
        // DTO -> Entity 변환 (삭제는 uid만 있으면 충분하지만, list 재조회 위해 roleId/menuLevel도 필요)
        FwRoleMenu entity = new FwRoleMenu();
        entity.setUid(param.getUid());
        service.delete(entity);
        message.setStatus(StatusEnum.OK);
        List<FwRoleMenu> list = service.list(param.getRoleId(), param.getMenuLevel());
        message.setStatus(StatusEnum.OK);
        message.setData(list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }


    @PostMapping("/sub/save")
    public ResponseEntity<Object> subSave(@Valid @RequestBody RoleMenuSubSaveRequestDto param) {
        Message message = new Message();
        // DTO -> Entity 변환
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
    public ResponseEntity<Object> subDelete(@Valid @RequestBody RoleMenuSubDeleteRequestDto param) {
        Message message = new Message();
        // DTO -> Entity 변환
        FwRoleMenu entity = new FwRoleMenu();
        entity.setUid(param.getUid());
        service.delete(entity);
        message.setStatus(StatusEnum.OK);
        List<FwRoleMenu> list = service.list(param.getRoleId(), param.getMenuLevel());
        message.setStatus(StatusEnum.OK);
        message.setData(list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/sub/act/save")
    public ResponseEntity<Object> subActSave(@Valid @RequestBody RoleMenuSubActSaveRequestDto param) {
        Message message = new Message();
        // DTO -> Entity 변환
        FwRoleMenu entity = new FwRoleMenu();
        entity.setUid(param.getUid());
        entity.setIsActive(param.getIsActive());
        service.actSave(entity);
        message.setStatus(StatusEnum.OK);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }



}
