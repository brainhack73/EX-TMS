package com.api.framework.controller;

import com.api.dto.Message;
import com.api.dto.StatusEnum;
import com.api.framework.dto.ProgramListRequestDto;
import com.api.framework.dto.ProgramSaveRequestDto;
import com.api.framework.dto.ProgramDeleteRequestDto;
import com.api.framework.entity.FwProgramInfo;
import com.api.framework.service.ProgramInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/prg")
public class ProgramController {

    @Autowired
    ProgramInfoService service;

    @PostMapping("/list")
    public ResponseEntity<Object> prg(@Valid @RequestBody ProgramListRequestDto param) {
        Message message = new Message();
        List<FwProgramInfo> list = service.getPrgList(param.getHouseCd());
        message.setStatus(StatusEnum.OK);
        message.setData(list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<Object> prgSave(@Valid @RequestBody ProgramSaveRequestDto param) {
        Message message = new Message();
        FwProgramInfo entity = new FwProgramInfo();
        entity.setPrgCd(param.getPrgCd());
        entity.setHouseCd(param.getHouseCd());
        entity.setPrgNm(param.getPrgNm());
        entity.setPrgUrl(param.getPrgUrl());
        entity.setIsUse(param.getIsUse());
        entity.setPrgDesc(param.getPrgDesc());
        entity.setRemark(param.getRemark());
        FwProgramInfo result = service.fwPrgSave(entity);
        if(result != null) {
            message.setStatus(StatusEnum.OK);
        } else {
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
        }

        List<FwProgramInfo> list = service.getPrgList(param.getHouseCd());
        message.setStatus(StatusEnum.OK);
        message.setData(list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }
    @PostMapping("/delete")
    public ResponseEntity<Object> prgDelete(@Valid @RequestBody ProgramDeleteRequestDto param) {
        Message message = new Message();
        FwProgramInfo entity = new FwProgramInfo();
        entity.setPrgCd(param.getPrgCd());
        entity.setHouseCd(param.getHouseCd());
        service.fwPrgDelete(entity);
        message.setStatus(StatusEnum.OK);
        List<FwProgramInfo> list = service.getPrgList(param.getHouseCd());
        message.setStatus(StatusEnum.OK);
        message.setData(list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

}