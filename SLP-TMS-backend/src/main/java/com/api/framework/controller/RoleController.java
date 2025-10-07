package com.api.framework.controller;

import com.api.dto.Message;
import com.api.dto.StatusEnum;
import com.api.framework.dto.RoleGroupListRequestDto;
import com.api.framework.dto.RoleGroupSaveRequestDto;
import com.api.framework.dto.RoleGroupDeleteRequestDto;
import com.api.framework.entity.FwRoleGroup;
import com.api.framework.service.RoleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/role")
public class RoleController {

    @Autowired
    RoleService service;

    Logger logger = LoggerFactory.getLogger(RoleController.class);

    @PostMapping("/list")
    public ResponseEntity<Object> list(@Valid @RequestBody RoleGroupListRequestDto param) {
        Message message = new Message();
        List<FwRoleGroup> list = service.getList(param.getHouseCd());
        message.setStatus(StatusEnum.OK);
        message.setData(list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<Object> save(@Valid @RequestBody RoleGroupSaveRequestDto param) {
        Message message = new Message();
        FwRoleGroup entity = new FwRoleGroup();
        entity.setId(param.getId());
        entity.setHouseCd(param.getHouseCd());
        entity.setRoleName(param.getRoleName());
        entity.setDescription(param.getDescription());
        FwRoleGroup result = service.save(entity);
        if(result != null) {
            message.setStatus(StatusEnum.OK);
        } else {
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
        }

        List<FwRoleGroup> list = service.getList(param.getHouseCd());
        message.setStatus(StatusEnum.OK);
        message.setData(list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }
    @PostMapping("/delete")
    public ResponseEntity<Object> delete(@Valid @RequestBody RoleGroupDeleteRequestDto param) {
        Message message = new Message();
        FwRoleGroup entity = new FwRoleGroup();
        entity.setId(param.getId());
        entity.setHouseCd(param.getHouseCd());
        service.delete(entity);
        message.setStatus(StatusEnum.OK);
        List<FwRoleGroup> list = service.getList(param.getHouseCd());
        message.setStatus(StatusEnum.OK);
        message.setData(list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

}
