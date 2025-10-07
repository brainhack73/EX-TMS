package com.api.framework.controller;

import com.api.dto.Message;
import com.api.dto.StatusEnum;
import com.api.framework.entity.FwRoleGroup;
import com.api.framework.entity.FwUserRole;
import com.api.framework.service.UserRoleService;
import com.api.framework.dto.UserRoleListRequestDto;
import com.api.framework.dto.UserRoleSaveRequestDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/user/role")
public class UserRoleController {

    @Autowired
    UserRoleService service;

    Logger logger = LoggerFactory.getLogger(UserRoleController.class);

    @PostMapping("/list")
    public ResponseEntity<Object> list(@Valid @RequestBody UserRoleListRequestDto param) {
        Message message = new Message();
        FwUserRole fwUserRole = new FwUserRole();
        fwUserRole.setUserUid(param.getUserUid());
        fwUserRole.setHouseCd(param.getHouseCd());
        List<FwUserRole> list = service.getList(fwUserRole);
        message.setStatus(StatusEnum.OK);
        message.setData(list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<Object> save(@Valid @RequestBody UserRoleSaveRequestDto param) {
        Message message = new Message();
        FwUserRole entity = new FwUserRole();
        entity.setUserUid(param.getUserUid());
        entity.setRoleId(param.getRoleId());
        entity.setHouseCd(param.getHouseCd());
        FwUserRole result = service.save(entity);
        if(result != null) {
            message.setStatus(StatusEnum.OK);
        } else {
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
        }
        message.setStatus(StatusEnum.OK);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }
//    @PostMapping("/delete")
//    public ResponseEntity<Object> delete(@RequestBody FwRoleGroup param) {
//        Message message = new Message();
//        service.delete(param);
//        message.setStatus(StatusEnum.OK);
//        List<FwRoleGroup> list = service.getList();
//        message.setStatus(StatusEnum.OK);
//        message.setData(list);
//        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
//    }

}
