package com.api.framework.controller;
import com.api.dto.Message;
import com.api.dto.StatusEnum;
import com.api.framework.service.CompanyService;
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
import springfox.documentation.spring.web.readers.parameter.ParameterNameReader;

import com.api.framework.dto.CompanyInitListRequestDto;
import com.api.framework.dto.CompanySelectListRequestDto;
import javax.validation.Valid;

import java.util.HashMap;
import com.api.framework.dto.CompanyMgtDtlListRequestDto;
import com.api.framework.dto.CompanyApprDtlListRequestDto;
import com.api.framework.dto.CompanyApprUpdateRequestDto;
import com.api.framework.dto.CompanyMemberInitListRequestDto;
import com.api.framework.dto.CompanyMemberSelectListRequestDto;
import com.api.framework.dto.CompanyMemberStatusUpdateRequestDto;

@RestController
@RequestMapping("/company")
public class CompanyController {
    @Autowired
    CompanyService service;
    Logger logger = LoggerFactory.getLogger(CompanyController.class);
    // @Autowired
    // private ParameterNameReader parameterNameReader;

    @PostMapping("/mgt/initList")
    public ResponseEntity<Object> initList(@Valid @RequestBody CompanyInitListRequestDto param, Authentication authentication) {
        Message message = new Message();
        try {
            String name = authentication.getName();
            logger.debug(param.toString());
            System.out.println(param.toString());
            // DTO -> HashMap 변환
            HashMap<String, Object> paramMap = new HashMap<>();
            paramMap.put("houseCd", param.getHouseCd());
            paramMap.put("comCd", param.getComCd());
            paramMap.put("userId", name);
            if (param.getBizFldCd() != null) paramMap.put("bizFldCd", param.getBizFldCd());
            if (param.getComNm() != null) paramMap.put("comNm", param.getComNm());
            HashMap<String, Object> result = service.initList(paramMap);
            message.setData(result);
            message.setStatus(StatusEnum.OK);
            message.setMessage("SUCCESS");
        }catch (Exception e ){
            e.printStackTrace();
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }
    @PostMapping("/mgt/selectList")
    public ResponseEntity<Object> selectList(@Valid @RequestBody CompanySelectListRequestDto param, Authentication authentication) {
        Message message = new Message();
        try {
            String name = authentication.getName();
            // DTO -> HashMap 변환
            HashMap<String, Object> paramMap = new HashMap<>();
            paramMap.put("houseCd", param.getHouseCd());
            paramMap.put("comCd", param.getComCd());
            paramMap.put("userId", name);
            if (param.getBizFldCd() != null) paramMap.put("bizFldCd", param.getBizFldCd());
            if (param.getComNm() != null) paramMap.put("comNm", param.getComNm());
            HashMap<String, Object> result = service.selectList(paramMap);
            message.setData(result);
            message.setStatus(StatusEnum.OK);
            message.setMessage("SUCCESS");
        }catch (Exception e ){
            e.printStackTrace();
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }
    @PostMapping("/mgt/dtl/list")
    public ResponseEntity<Object> mgtDtlList(@Valid @RequestBody CompanyMgtDtlListRequestDto param, Authentication authentication) {
        Message message = new Message();
        try {
            String name = authentication.getName();
            // DTO -> HashMap 변환
            HashMap<String, Object> paramMap = new HashMap<>();
            paramMap.put("houseCd", param.getHouseCd());
            paramMap.put("comId", param.getComId());
            paramMap.put("userId", name);
            HashMap<String, Object> result = service.mgtDtlList(paramMap);
            message.setData(result);
            message.setStatus(StatusEnum.OK);
            message.setMessage("SUCCESS");
        }catch (Exception e ){
            e.printStackTrace();
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }
    @PostMapping("/appr/dtl/list")
    public ResponseEntity<Object> apprDtlList(@Valid @RequestBody CompanyApprDtlListRequestDto param, Authentication authentication) {
        Message message = new Message();
        try {
            String name = authentication.getName();
            // DTO -> HashMap 변환
            HashMap<String, Object> paramMap = new HashMap<>();
            paramMap.put("houseCd", param.getHouseCd());
            paramMap.put("comId", param.getComId());
            paramMap.put("userId", name);
            HashMap<String, Object> result = service.apprDtlList(paramMap);
            message.setData(result);
            message.setStatus(StatusEnum.OK);
            message.setMessage("SUCCESS");
        }catch (Exception e ){
            e.printStackTrace();
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }
    @PostMapping("/appr/update")
    public ResponseEntity<Object> apprUpdate(@Valid @RequestBody CompanyApprUpdateRequestDto param, Authentication authentication) {
        Message message = new Message();
        try {
            String name = authentication.getName();
            // DTO -> HashMap 변환
            HashMap<String, Object> paramMap = new HashMap<>();
            paramMap.put("houseCd", param.getHouseCd());
            paramMap.put("comId", param.getComId());
            paramMap.put("userId", name);
            paramMap.put("user", param.getUser());
            paramMap.put("company", param.getCompany());
            paramMap.put("bizList", param.getBizList());
            HashMap<String, Object> result = service.apprUpdate(paramMap);
            message.setData(result);
            message.setStatus(StatusEnum.OK);
            message.setMessage("SUCCESS");
        }catch (Exception e ){
            e.printStackTrace();
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }
    @PostMapping("/member/initList")
    public ResponseEntity<Object> memberInitList(@Valid @RequestBody CompanyMemberInitListRequestDto param, Authentication authentication) {
        Message message = new Message();
        try {
            String name = authentication.getName();
            logger.debug(param.toString());
            System.out.println(param.toString());
            // DTO -> HashMap 변환
            HashMap<String, Object> paramMap = new HashMap<>();
            paramMap.put("houseCd", param.getHouseCd());
            paramMap.put("comCd", param.getComCd());
            paramMap.put("userId", name);
            if (param.getStatusCd() != null) paramMap.put("statusCd", param.getStatusCd());
            if (param.getUsrNm() != null) paramMap.put("usrNm", param.getUsrNm());
            HashMap<String, Object> result = service.memberInitList(paramMap);
            message.setData(result);
            message.setStatus(StatusEnum.OK);
            message.setMessage("SUCCESS");
        }catch (Exception e ){
            e.printStackTrace();
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }
    @PostMapping("/member/selectList")
    public ResponseEntity<Object> memberSelectList(@Valid @RequestBody CompanyMemberSelectListRequestDto param, Authentication authentication) {
        Message message = new Message();
        try {
            String name = authentication.getName();
            logger.debug(param.toString());
            System.out.println(param.toString());
            // DTO -> HashMap 변환
            HashMap<String, Object> paramMap = new HashMap<>();
            paramMap.put("houseCd", param.getHouseCd());
            paramMap.put("comCd", param.getComCd());
            paramMap.put("userId", name);
            if (param.getStatusCd() != null) paramMap.put("statusCd", param.getStatusCd());
            if (param.getUsrNm() != null) paramMap.put("usrNm", param.getUsrNm());
            HashMap<String, Object> result = service.memberSelectList(paramMap);
            message.setData(result);
            message.setStatus(StatusEnum.OK);
            message.setMessage("SUCCESS");
        }catch (Exception e ){
            e.printStackTrace();
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }
    
    @PostMapping("/member/updateStatus")
    public ResponseEntity<Object> updateMemberStatus(@Valid @RequestBody CompanyMemberStatusUpdateRequestDto param, Authentication authentication) {
        Message message = new Message();
        try {
            String name = authentication.getName();
            logger.debug(param.toString());
            System.out.println(param.toString());
            
            HashMap<String, Object> result = new HashMap<>();
            int totalUpdateCount = 0;
            
            // 각 멤버의 상태를 업데이트
            for (CompanyMemberStatusUpdateRequestDto.MemberStatusUpdate member : param.getMemberList()) {
                HashMap<String, Object> paramMap = new HashMap<>();
                paramMap.put("houseCd", param.getHouseCd());
                paramMap.put("usrId", member.getUsrId());
                paramMap.put("usrStCd", member.getUsrStCd());
                paramMap.put("lstChgUsrId", name);
                
                HashMap<String, Object> updateResult = service.updateMemberStatus(paramMap);
                if ("SUCCESS".equals(updateResult.get("message"))) {
                    totalUpdateCount += (Integer) updateResult.get("updateCount");
                }
            }
            
            result.put("totalUpdateCount", totalUpdateCount);
            message.setData(result);
            message.setStatus(StatusEnum.OK);
            message.setMessage("SUCCESS");
        }catch (Exception e ){
            e.printStackTrace();
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }
}
