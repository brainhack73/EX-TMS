package com.api.framework.controller;

import com.api.biz.dto.Tpa050mForm;
import com.api.biz.entity.Tpa040m;
import com.api.dto.Message;
import com.api.dto.StatusEnum;
import com.api.framework.dto.FwUserDTO;
import com.api.framework.dto.UserDupCheckRequestDto;
import com.api.framework.dto.UserFindIdRequestDto;
import com.api.framework.dto.UserUpdatePasswordRequestDto;
import com.api.framework.dto.UserCheckIdRequestDto;
import com.api.framework.dto.UserCheckRequestDto;
import com.api.framework.dto.UserInfoRequestDto;
import com.api.framework.dto.UserUpdateInfoRequestDto;
import com.api.framework.dto.UserJoinCompanyRequestDto;
import com.api.framework.dto.UserJoinUserDto;
import com.api.framework.dto.UserJoinCompanyDto;
import com.api.framework.dto.UserBizInfoDto;
import com.api.framework.dto.UserBizListRequestDto;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService service;

    Logger logger = LoggerFactory.getLogger(UserController.class);

    @PostMapping("/list")
    public ResponseEntity<Object> list() {
        Message message = new Message();
        List<FwUserDTO> list = service.getList();
        message.setStatus(StatusEnum.OK);
        message.setData(list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }


    @PostMapping("/save")
    public ResponseEntity<Object> joinMemberShipSave(@Valid @RequestBody Tpa050mForm tpa050mForm) {
        Message message = new Message();
        try {
            HashMap<String,Object>  result = service.joinMemberShipSave(tpa050mForm);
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
    
    @PostMapping("/comp/list")
    public ResponseEntity<Object> searchCompanies() {
        Message message = new Message();
        List<Tpa040m> list = service.searchCompanies();
        message.setStatus(StatusEnum.OK);
        message.setData(list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/comp/check")
    public ResponseEntity<Object> dupCheck(@Valid @RequestBody UserDupCheckRequestDto dto) {
        Message message = new Message();
        try {
            HashMap<String, Object> param = new HashMap<>();
            param.put("checkType", dto.getCheckType());
            param.put("checkNo", dto.getCheckNo());
            HashMap<String,Object> result =  service.isCheckIdentity(param);

            message.setData(result.get("data"));
            message.setStatus(result == null ? StatusEnum.OK : StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }
    
    @PostMapping("/find/id")
    public ResponseEntity<Object> findId(@Valid @RequestBody UserFindIdRequestDto dto) {
        Message message = new Message();
        try {
            HashMap<String, Object> param = new HashMap<>();
            param.put("usrNm", dto.getUsrNm());
            param.put("usrHhpNo", dto.getUsrHhpNo());
            HashMap<String,Object> result =  service.findId(param);
            message.setData(result.get("data"));
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/update/password")
    public ResponseEntity<Object> joinMemberShipSave(@Valid @RequestBody UserUpdatePasswordRequestDto dto) {
        Message message = new Message();
        try {
            HashMap<String, Object> param = new HashMap<>();
            param.put("usrId", dto.getUsrId());
            param.put("newPassword", dto.getNewPassword());
            HashMap<String,Object>  result = service.updateNewPassword(param);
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

    @PostMapping("/new/pw/send")
    public ResponseEntity<Object> sendNewPw(@Valid @RequestBody UserFindIdRequestDto dto) {
        Message message = new Message();
        try {
            HashMap<String, Object> param = new HashMap<>();
            param.put("usrNm", dto.getUsrNm());
            param.put("usrHhpNo", dto.getUsrHhpNo());
            HashMap<String,Object> result =  service.sendNewPw(param);
            message.setData(result.get("data"));
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/check/id")
    public ResponseEntity<Object> checkId(@Valid @RequestBody UserCheckIdRequestDto dto) {
        Message message = new Message();
        try {
            HashMap<String, Object> param = new HashMap<>();
            param.put("usrId", dto.getUsrId());
            param.put("usrNm", dto.getUsrNm());
            HashMap<String,Object> result =  service.checkId(param);
            message.setData(result.get("data"));
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/check")
    public ResponseEntity<Object> check(@Valid @RequestBody UserCheckRequestDto dto) {
        Message message = new Message();
        try {
            HashMap<String, Object> param = new HashMap<>();
            param.put("usrId", dto.getUsrId());
            param.put("houseCd", dto.getHouseCd());
            param.put("comId", dto.getComId());
            HashMap<String,Object> result =  service.check(param);
            message.setData(result.get("data"));
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }


    @PostMapping("/comp/save")
    public ResponseEntity<Object> joinCompanySave(@Valid @RequestBody UserJoinCompanyRequestDto dto) {
        Message message = new Message();
        try {
            HashMap<String, Object> param = new HashMap<>();
            
            // DTO를 HashMap으로 변환
            HashMap<String, Object> userMap = new HashMap<>();
            userMap.put("usrId", dto.getUser().getUsrEmail()); // usrEmail을 usrId로 사용
            userMap.put("usrPw", dto.getUser().getUsrPw());
            userMap.put("usrNm", dto.getUser().getUsrNm());
            userMap.put("usrEmail", dto.getUser().getUsrEmail());
            userMap.put("usrTelNo", dto.getUser().getUsrTelNo());
            userMap.put("usrHhpNo", dto.getUser().getUsrHhpNo());
            userMap.put("usrStCd", dto.getUser().getUsrStCd());
            
            HashMap<String, Object> companyMap = new HashMap<>();
            companyMap.put("comNm", dto.getCompany().getComNm());
            companyMap.put("comRegNo", dto.getCompany().getComRegNo());
            companyMap.put("repTelNo", dto.getCompany().getRepTelNo());
            companyMap.put("repEmail", dto.getCompany().getRepEmail());
            companyMap.put("zipCd", dto.getCompany().getZipCd());
            companyMap.put("bsAddr", dto.getCompany().getBsAddr());
            companyMap.put("dtAddr", dto.getCompany().getDtAddr());
            companyMap.put("delYn", dto.getCompany().getDelYn() != null ? dto.getCompany().getDelYn() : "N");
            
            // bizList를 HashMap 리스트로 변환
            List<HashMap<String, Object>> bizListMap = new ArrayList<>();
            if (dto.getBizList() != null) {
                for (UserBizInfoDto bizDto : dto.getBizList()) {
                    HashMap<String, Object> bizMap = new HashMap<>();
                    bizMap.put("bizFldCd", bizDto.getBizFldCd());
                    bizMap.put("bizFldNm", bizDto.getBizFldNm());
                    bizMap.put("isChecked", bizDto.isChecked());
                    bizMap.put("houseCd", "100"); // 자동으로 houseCd 설정
                    bizListMap.add(bizMap);
                }
            }
            
            param.put("user", userMap);
            param.put("company", companyMap);
            param.put("bizList", bizListMap);
            param.put("houseCd", "100"); // 기본값 설정
            
            HashMap<String,Object>  result = service.joinCompanySave(param);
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
            e.printStackTrace();
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }
    
    @PostMapping("/comp/biz/list")
    public ResponseEntity<Object> bizList(@Valid @RequestBody UserBizListRequestDto dto, Authentication auth) {
        Message message = new Message();
        try {
            HashMap<String, Object> param = new HashMap<>();
            param.put("usrId", auth.getName());
            param.put("houseCd", dto.getHouseCd());
            HashMap<String,Object> result =  service.bizList(param);

            message.setData(result.get("data"));
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/comp/biz/master/list")
    public ResponseEntity<Object> bizMasterList(@RequestBody(required = false) UserBizListRequestDto dto) {
        Message message = new Message();
        try {
            HashMap<String, Object> param = new HashMap<>();
            String houseCd = (dto != null && dto.getHouseCd() != null && !dto.getHouseCd().trim().isEmpty()) ? dto.getHouseCd() : "100";
            String comCd = (dto != null && dto.getComCd() != null && !dto.getComCd().trim().isEmpty()) ? dto.getComCd() : "SLP01";
            param.put("houseCd", houseCd);
            param.put("comCd", comCd);
            
            // 디버깅용 로그 추가
            System.out.println("=== 업무분야 조회 디버깅 ===");
            System.out.println("dto: " + (dto != null ? dto.toString() : "null"));
            System.out.println("dto.getHouseCd(): " + (dto != null && dto.getHouseCd() != null ? dto.getHouseCd() : "null"));
            System.out.println("dto.getComCd(): " + (dto != null && dto.getComCd() != null ? dto.getComCd() : "null"));
            System.out.println("최종 houseCd: " + houseCd);
            System.out.println("최종 comCd: " + comCd);
            System.out.println("param: " + param.toString());
            System.out.println("=========================");
            
            HashMap<String,Object> result = service.bizMasterList(param);

            message.setData(result.get("data"));
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/info")
    public ResponseEntity<Object> userInfo(@Valid @RequestBody UserInfoRequestDto dto) {
        Message message = new Message();
        try {
            HashMap<String,Object> result =  service.userInfo(dto.getUsrId(), dto.getHouseCd());
            message.setData(result.get("data"));
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/update/info")
    public ResponseEntity<Object> updateUserInfo(@Valid @RequestBody UserUpdateInfoRequestDto dto, Authentication auth) {
        Message message = new Message();
        try {
            HashMap<String, Object> param = new HashMap<>();
            param.put("usrId", dto.getUsrId());
            param.put("houseCd", dto.getHouseCd());
            param.put("comId", dto.getComId());
            param.put("usrNm", dto.getUsrNm());
            param.put("usrHhpNo", dto.getUsrHhpNo());
            param.put("passwd", dto.getPasswd());
            param.put("newPasswd", dto.getNewPasswd());
            param.put("bizList", dto.getBizList());
            param.put("usrId", auth.getName());
            HashMap<String,Object> result = service.updateUserInfo(dto.getUsrId(), dto.getHouseCd(), dto.getComId(), dto.getUsrNm(), dto.getUsrHhpNo());
            service.updateBizInfo(param);
            if( dto.getPasswd() != null && dto.getNewPasswd() != null && !dto.getPasswd().isEmpty() && dto.getPasswd().equals(dto.getPasswd()) ){
                HashMap<String,Object> pwMap = new HashMap<>();
                pwMap.put("usrId" , auth.getName());
                pwMap.put("Password", dto.getPasswd());
                service.updatePassword(pwMap);
            }
            message.setData("");
            message.setStatus(StatusEnum.OK);
            message.setMessage(result.get("message").toString());
        }catch (Exception e ){
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
            message.setMessage(e.getMessage());
        }
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }
}