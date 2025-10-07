package com.api.framework.controller;

import com.api.dto.Message;
import com.api.dto.StatusEnum;
import com.api.framework.dto.FwUserDTO;
import com.api.framework.dto.CommCodeDtlListRequestDto;
import com.api.framework.dto.CommCodeSaveRequestDto;
import com.api.framework.dto.CommCodeDtlSaveRequestDto;
import com.api.framework.dto.CommCodeDeleteRequestDto;
import com.api.framework.dto.CommCodeDtlDeleteRequestDto;
import com.api.framework.entity.FwBoardMgt;
import com.api.framework.entity.FwCommonCode;
import com.api.framework.entity.FwCommonCodeDtl;
import com.api.framework.service.CommCodeService;
import com.api.framework.service.UserService;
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
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/CommCode")
public class CommCodeController {

    @Autowired
    CommCodeService service;

    Logger logger = LoggerFactory.getLogger(CommCodeController.class);

    @PostMapping("/commCodeList")
    public ResponseEntity<Object> commCodeList() {
        Message message = new Message();
        try {
            HashMap<String,Object> result = service.commCodeList();
            message.setData(result.get("data"));
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/commCodeDtlList")
    public ResponseEntity<Object> commCodeDtlList(@Valid @RequestBody CommCodeDtlListRequestDto param) {
        Message message = new Message();
        try {
            HashMap<String, Object> paramMap = new HashMap<>();
            paramMap.put("codeGrp", param.getCodeGrp());
            paramMap.put("houseCd", param.getHouseCd());
            paramMap.put("comCd", param.getComCd());
            HashMap<String,Object> result = service.commCodeDtlList(paramMap);
            message.setData(result.get("data"));
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/commCodeSave")
    public ResponseEntity<Object> commCodeSave(@Valid @RequestBody CommCodeSaveRequestDto param, Authentication authentication) {
        Message message = new Message();
        try {
            FwCommonCode commonCode = new FwCommonCode();
            commonCode.setId(param.getId());
            commonCode.setHouseCd(param.getHouseCd());
            commonCode.setComCd(param.getComCd());
            commonCode.setCodeGrp(param.getCodeGrp());
            commonCode.setCodeGrpNm(param.getCodeGrpNm());
            commonCode.setRef1(param.getRef1());
            commonCode.setRef2(param.getRef2());
            commonCode.setRef3(param.getRef3());
            commonCode.setRef4(param.getRef4());
            commonCode.setRef5(param.getRef5());
            commonCode.setOrderSeq(param.getOrderSeq());
            commonCode.setDelYn(param.getDelYn());
            commonCode.setFrstUsrId(authentication.getName());
            HashMap<String,Object> result = service.commCodeSave(commonCode,authentication);
            if(result.get("message") == "SUCCESS") {
                message.setData(result.get("data"));
                message.setStatus(StatusEnum.OK);
                message.setMessage(result.get("message").toString());
            }else{
                message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            }
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }

        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/list/save")
    public ResponseEntity<Object> commCodeSave(@Valid @RequestBody List<CommCodeSaveRequestDto> paramList, Authentication authentication) {
        Message message = new Message();
        try {
            List<FwCommonCode> commonCodeList = paramList.stream().map(param -> {
                FwCommonCode commonCode = new FwCommonCode();
                commonCode.setId(param.getId());
                commonCode.setHouseCd(param.getHouseCd());
                commonCode.setComCd(param.getComCd());
                commonCode.setCodeGrp(param.getCodeGrp());
                commonCode.setCodeGrpNm(param.getCodeGrpNm());
                commonCode.setRef1(param.getRef1());
                commonCode.setRef2(param.getRef2());
                commonCode.setRef3(param.getRef3());
                commonCode.setRef4(param.getRef4());
                commonCode.setRef5(param.getRef5());
                commonCode.setOrderSeq(param.getOrderSeq());
                commonCode.setDelYn(param.getDelYn());
                return commonCode;
            }).toList();

            HashMap<String,Object> result = service.commCodeSaveList(commonCodeList , authentication);
            if(result.get("message") == "SUCCESS") {
                message.setData(result.get("data"));
                message.setStatus(StatusEnum.OK);
                message.setMessage(result.get("message").toString());
            }else{
                message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            }
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }

        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/list/delete")
    public ResponseEntity<Object> commCodeDelete(@Valid @RequestBody List<CommCodeDeleteRequestDto> paramList, Authentication authentication) {
        Message message = new Message();
        try {
            List<FwCommonCode> commonCodeList = paramList.stream().map(param -> {
                FwCommonCode commonCode = new FwCommonCode();
                commonCode.setId(param.getId());
                return commonCode;
            }).toList();

            HashMap<String,Object> result = service.commCodeDeleteList(commonCodeList , authentication);
            if(result.get("message") == "SUCCESS") {
                message.setData(result.get("data"));
                message.setStatus(StatusEnum.OK);
                message.setMessage(result.get("message").toString());
            }else if(result.get("message") == "EXIST") {
                message.setData(result.get("data"));
                message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
                message.setMessage(result.get("message").toString());
            }else{
                message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            }
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }

        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/commCodeDtlSave")
    public ResponseEntity<Object> commCodeDtlSave(@Valid @RequestBody CommCodeDtlSaveRequestDto param, Authentication authentication) {
        Message message = new Message();
        try {
            FwCommonCodeDtl commonCodeDtl = new FwCommonCodeDtl();
            commonCodeDtl.setId(param.getId());
            commonCodeDtl.setHouseCd(param.getHouseCd());
            commonCodeDtl.setComCd(param.getComCd());
            commonCodeDtl.setCode(param.getCode());
            commonCodeDtl.setCodeNm(param.getCodeNm());
            commonCodeDtl.setRef1(param.getRef1());
            commonCodeDtl.setRef2(param.getRef2());
            commonCodeDtl.setRef3(param.getRef3());
            commonCodeDtl.setRef4(param.getRef4());
            commonCodeDtl.setRef5(param.getRef5());
            commonCodeDtl.setOrderSeq(param.getOrderSeq());
            System.out.println("=== 상세코드 저장 디버그 ===");
            System.out.println("받은 codeGrp 값: " + param.getCodeGrp());
            commonCodeDtl.setCodeGrp(param.getCodeGrp());
            commonCodeDtl.setUseYn(param.getUseYn());
            commonCodeDtl.setDelYn(param.getDelYn());
            HashMap<String,Object> result = service.commCodeDtlSave(commonCodeDtl, authentication);
            if(result.get("message") == "SUCCESS") {
                message.setData(result.get("data"));
                message.setStatus(StatusEnum.OK);
                message.setMessage(result.get("message").toString());
            }else{
                message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            }
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }

        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/list/dtl/save")
    public ResponseEntity<Object> commCodeDtlSave(@Valid @RequestBody List<CommCodeDtlSaveRequestDto> paramList, Authentication authentication) {
        Message message = new Message();
        try {
            List<FwCommonCodeDtl> commonCodeDtlList = paramList.stream().map(param -> {
                System.out.println("=== 다중 상세코드 저장 디버그 ===");
                System.out.println("받은 codeGrp 값: " + param.getCodeGrp());
                FwCommonCodeDtl commonCodeDtl = new FwCommonCodeDtl();
                commonCodeDtl.setId(param.getId());
                commonCodeDtl.setHouseCd(param.getHouseCd());
                commonCodeDtl.setComCd(param.getComCd());
                commonCodeDtl.setCode(param.getCode());
                commonCodeDtl.setCodeNm(param.getCodeNm());
                commonCodeDtl.setRef1(param.getRef1());
                commonCodeDtl.setRef2(param.getRef2());
                commonCodeDtl.setRef3(param.getRef3());
                commonCodeDtl.setRef4(param.getRef4());
                commonCodeDtl.setRef5(param.getRef5());
                commonCodeDtl.setOrderSeq(param.getOrderSeq());
                commonCodeDtl.setCodeGrp(param.getCodeGrp());
                commonCodeDtl.setUseYn(param.getUseYn());
                commonCodeDtl.setDelYn(param.getDelYn());
                return commonCodeDtl;
            }).toList();

            HashMap<String,Object> result = service.commCodeSaveDtlList(commonCodeDtlList , authentication);
            if(result.get("message") == "SUCCESS") {
                message.setData(result.get("data"));
                message.setStatus(StatusEnum.OK);
                message.setMessage(result.get("message").toString());
            }else{
                message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            }
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }

        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/list/dtl/delete")
    public ResponseEntity<Object> commCodeDtlDelete(@Valid @RequestBody List<CommCodeDtlDeleteRequestDto> paramList) {
        Message message = new Message();
        try {
            List<FwCommonCodeDtl> commonCodeDtlList = paramList.stream().map(param -> {
                FwCommonCodeDtl commonCodeDtl = new FwCommonCodeDtl();
                commonCodeDtl.setId(param.getId());
                return commonCodeDtl;
            }).toList();

            HashMap<String,Object> result = service.commCodeDeleteDtlList(commonCodeDtlList );
            if(result.get("message") == "SUCCESS") {
                message.setData(result.get("data"));
                message.setStatus(StatusEnum.OK);
                message.setMessage(result.get("message").toString());
            }else{
                message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            }
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }

        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/commCodeDelete")
    public ResponseEntity<Object> commCodeDelete(@Valid @RequestBody CommCodeDeleteRequestDto param, Authentication authentication) {
        Message message = new Message();
        String userId = authentication.getName();
        FwCommonCode commonCode = new FwCommonCode();
        commonCode.setId(param.getId());
        service.commCodeDelete(commonCode, userId);
        message.setStatus(StatusEnum.OK);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/commCodeDtlDelete")
    public ResponseEntity<Object> codeDtlDelete(@Valid @RequestBody CommCodeDtlDeleteRequestDto param, Authentication authentication) {
        Message message = new Message();
        String userId = authentication.getName();
        FwCommonCodeDtl commonCodeDtl = new FwCommonCodeDtl();
        commonCodeDtl.setId(param.getId());
        service.codeDtlDelete(commonCodeDtl, userId);
        message.setStatus(StatusEnum.OK);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }
}
