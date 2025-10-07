package com.api.framework.controller;

import com.api.dto.Message;
import com.api.dto.StatusEnum;
import com.api.framework.entity.FwMenuRole;
import com.api.framework.service.MenuRoleService;
import com.api.framework.dto.MenuRoleListRequestDto;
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

import javax.validation.Valid;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/mrole")
public class MenuRoleController {

    @Autowired
    MenuRoleService  menuRoleService;

    Logger logger = LoggerFactory.getLogger(MenuRoleController.class);

    @PostMapping("/list")
    public ResponseEntity<Message>  getMenuList(@Valid @RequestBody MenuRoleListRequestDto param){

        Message message = new Message();
        FwMenuRole fwMenuRole = new FwMenuRole();
        fwMenuRole.setHouseCd(param.getHouseCd());
        fwMenuRole.setRoleId(param.getRoleId());
        List<FwMenuRole> list = menuRoleService.getList(fwMenuRole);

        message.setStatus(StatusEnum.OK);
        message.setData(list == null ? new ArrayList<FwMenuRole>() : list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<Object> save(@RequestBody FwMenuRole fwMenuRole, Authentication auth) {
        Message message = new Message();

        // 기존 데이터 조회
        FwMenuRole existingMenuRole = menuRoleService.findByRoleIdAndMenuCodeAndHouseCd(
                fwMenuRole.getRoleId(),
                fwMenuRole.getMenuCode(),
                fwMenuRole.getHouseCd()
        );

        if (existingMenuRole != null) {
            // 업데이트
            existingMenuRole.setIsActive(fwMenuRole.getIsActive());
            existingMenuRole.setLstChgUsrId(auth.getName());
            existingMenuRole.setLstChgDttm(Instant.now());
            FwMenuRole result = menuRoleService.save(existingMenuRole);
            message.setStatus(StatusEnum.OK);
            message.setData(result);
        } else {
            // 신규 저장
            fwMenuRole.setFrstUsrId(auth.getName());
            fwMenuRole.setFrstRgstDttm(Instant.now());
            FwMenuRole result = menuRoleService.save(fwMenuRole);
            message.setStatus(StatusEnum.OK);
            message.setData(result);
        }

        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }



}
