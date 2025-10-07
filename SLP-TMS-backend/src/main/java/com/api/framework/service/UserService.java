package com.api.framework.service;

import com.api.biz.dto.Tpa050mDto;
import com.api.biz.dto.Tpa050mForm;
import com.api.biz.entity.*;
import com.api.biz.repository.Tpa010mRepository;
import com.api.biz.repository.Tpa040mRepository;
import com.api.biz.repository.Tpa050mRepository;
import com.api.biz.repository.Tpa051dRepository;
import com.api.framework.dto.FwUserDTO;
import com.api.framework.entity.FwUser;
import com.api.framework.mapper.UserMapper;
import com.api.framework.repository.FwUserRepository;
import com.api.utils.common.PasswordUtil;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final FwUserRepository userRepository;

    @Autowired
    private final Tpa050mRepository tpa050mRepository;
    @Autowired
    private final Tpa040mRepository tpa040mRepository;
    @Autowired
    private final Tpa010mRepository tpa010mRepository;
    @Autowired
    private final Tpa051dRepository tpa051dRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private com.api.framework.mapper.CompanyMapper companyMapper;
    @Autowired
    private MailService mailService;
    Logger logger = LoggerFactory.getLogger(UserService.class);
    public Tpa050m getTpa050m(Tpa050mId id) {
        Optional<Tpa050m> tpa050m = tpa050mRepository.findByUsrId(id.getUsrId(), id.getHouseCd());
        return tpa050m.orElse(null);
    }


    public Tpa010m getTpa010m(Tpa050mId id) {
        Optional<Tpa010m> Tpa010m = tpa010mRepository.findByHouseCd(id.getHouseCd());
        return Tpa010m.orElse(null);
    }

    @Transactional
    public List<FwUserDTO>  getList(){
        List<FwUser> users = userRepository.findAllByIsWelder("N");

        // FwUser 리스트를 FwUserDTO 리스트로 변환
        List<FwUserDTO> userDTOs = users.stream()
                .map(FwUserDTO::new)  // FwUser에서 FwUserDTO로 변환
                .collect(Collectors.toList());
        return users.isEmpty() ? null : userDTOs;
    }


    @Transactional
    public FwUser updateTokenAndRefToken(String userId, String token, String refToken) {
        FwUser user = userRepository.findByUserId(userId);
        if (user != null) {
            user.setToken(token);
            user.setReToken(refToken);
            return user;
        }
        return null;
    }


    public FwUser  findByUserId(String userId){
        return userRepository.findByUserId(userId);
    }
    
    public boolean isUserActive(String userId, String houseCd) {
        try {
            Tpa050mId tpa050mId = new Tpa050mId();
            tpa050mId.setUsrId(userId);
            tpa050mId.setHouseCd(houseCd);
            
            Tpa050m tpa050m = tpa050mRepository.findById(tpa050mId).orElse(null);
            if (tpa050m != null) {
                String usrStCd = tpa050m.getUsrStCd();
                // 상태가 '01'(Active)이면 true 반환
                return "01".equals(usrStCd);
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public HashMap<String,Object> joinMemberShipSave(Tpa050mForm tpa050mForm){
        HashMap<String,Object> result = new HashMap<>();
        try {
            FwUser fwUser = new FwUser();
            //fwUser.setUserId(tpa050mForm.getUsrEmail().toString().split("@")[0]);
            fwUser.setUserId(tpa050mForm.getUsrEmail().toString());
            fwUser.setPwd(passwordEncoder.encode(tpa050mForm.getUsrPw()));
            fwUser.setHouseCd(tpa050mForm.getHouseCd());
            fwUser.setIsWelder("N");
            userRepository.save(fwUser);

            Tpa050mDto dto = Tpa050mDto.builder()
                    .houseCd(tpa050mForm.getHouseCd())
                    .usrId(tpa050mForm.getUsrEmail())
                    .comId(tpa050mForm.getComId())
                    .usrPw(passwordEncoder.encode(tpa050mForm.getUsrPw()))
                    .usrNm(tpa050mForm.getUsrNm())
                    .usrEmail(tpa050mForm.getUsrEmail())
                    .usrHhpNo(tpa050mForm.getUsrHhpNo())
                    .usrTelNo(tpa050mForm.getUsrTelNo())
                    .frstUsrId(tpa050mForm.getUsrEmail())
                    .frstRgstDttm(Instant.now())
                    .admYn(tpa050mForm.getAdmYn())
                    .usrStCd("02") // 회원가입 시 기본 상태를 Suspended로 설정
                    .delYn("N")
                    .build();

            tpa050mRepository.save(dto.toEntity());
            result.put("message", "SUCCESS");
        }catch (Exception e){
            result.put("message", "FAIL");
            e.printStackTrace();
        }
        return result;
    }
    public List<Tpa040m> searchCompanies(){
        return tpa040mRepository.findByOrderByComNm();
    }
    public  HashMap<String,Object> findId( HashMap<String,Object> map){
        HashMap<String,Object> result = new HashMap<>();
        try {
            String usrNm = map.get("usrNm").toString();
            String usrHhpNo = map.get("usrHhpNo").toString();
            List<Tpa050m>  tpa050ms = tpa050mRepository.findByUsrNmAndUsrHhpNo(usrNm,usrHhpNo);
            result.put("data",tpa050ms);
            result.put("message", "SUCCESS");
        }catch (Exception e){
            result.put("message", "FAIL");
            e.printStackTrace();
        }
        return result;
    }
    public HashMap<String,Object> updateNewPassword(HashMap<String,Object> map){
        HashMap<String,Object> result = new HashMap<>();

        try {
            FwUser fwUser = new FwUser();
            //fwUser.setUserId(tpa050mForm.getUsrEmail().toString().split("@")[0]);
            //String userId = "suny410jiny@naver.com";
            String userId = map.get("usrId").toString();
            String newPw = passwordEncoder.encode(map.get("newPassword").toString());
            userMapper.updatePw(userId, newPw);
            userMapper.updatePwTpa050m(userId, newPw);
            mailService.sendMail(userId, "임시비밀번호", "신규 패스워드는 " + map.get("newPassword") + " 입니다.");
            userMapper.updateLoginCntInit(userId);
            result.put("message", "SUCCESS");
        }catch (Exception e){
            result.put("message", "FAIL");
            e.printStackTrace();
        }
        return result;
    }

    public HashMap<String,Object> updatePassword(HashMap<String,Object> map){
        HashMap<String,Object> result = new HashMap<>();

        try {
            FwUser fwUser = new FwUser();
            String userId = map.get("usrId").toString();
            userMapper.updatePw(userId,passwordEncoder.encode(map.get("Password").toString()));
            userMapper.updatePwTpa050m(userId,passwordEncoder.encode(map.get("Password").toString()));
            result.put("message", "SUCCESS");
        }catch (Exception e){
            result.put("message", "FAIL");
            e.printStackTrace();
        }
        return result;
    }

    public  HashMap<String,Object> sendNewPw( HashMap<String,Object> map){
        HashMap<String,Object> result = new HashMap<>();
        try {
            String usrNm = map.get("usrNm").toString();
            String usrHhpNo = map.get("usrHhpNo").toString();
            List<Tpa050m>  tpa050ms = tpa050mRepository.findByUsrNmAndUsrHhpNo(usrNm,usrHhpNo);
            result.put("data",tpa050ms);
            result.put("message", "SUCCESS");
        }catch (Exception e){
            result.put("message", "FAIL");
            e.printStackTrace();
        }
        return result;
    }

    public HashMap<String,Object> checkId(HashMap<String,Object> map){
        HashMap<String,Object> result = new HashMap<>();
        try {
            String usrId = map.get("usrId").toString();
            String usrNm = map.get("usrNm").toString();

            HashMap<String,Object> cntMap = userMapper.selectByUsrIdAndUsrNm(usrId, usrNm);
            boolean isIdentity = Integer.parseInt(cntMap.get("idCnt").toString()) > 0;

            if(isIdentity){
                // ✅ 임시 비밀번호 생성
                String tempPassword = PasswordUtil.generateTempPassword(10);

                // ✅ 비밀번호 DB 업데이트
                userMapper.updatePw(usrId, passwordEncoder.encode(tempPassword));
                userMapper.updatePwTpa050m(usrId, passwordEncoder.encode(tempPassword));

                // ✅ 메일 발송
                mailService.sendMail(usrId, "임시비밀번호", "신규 패스워드는 " + tempPassword + " 입니다.");
            }

            result.put("data", isIdentity);
            result.put("message", "SUCCESS");
        } catch (Exception e) {
            result.put("message", "FAIL");
            e.printStackTrace();
        }
        return result;
    }

    public  HashMap<String,Object> check( HashMap<String,Object> map){
        HashMap<String,Object> result = new HashMap<>();
        try {
            String usrId = map.get("usrId").toString();
            String houseCd = map.get("houseCd").toString();
            String comId = map.get("comId").toString();
            HashMap<String,Object> cntMap = userMapper.selectByUsrId(usrId, houseCd, comId);
            boolean isIdentity = Integer.parseInt(cntMap.get("idCnt").toString()) > 0 ? true : false;
            result.put("data",isIdentity);
            result.put("message", "SUCCESS");
        }catch (Exception e){
            result.put("message", "FAIL");
            e.printStackTrace();
        }
        return result;
    }


    public  HashMap<String,Object> isCheckIdentity( HashMap<String,Object> map){
        HashMap<String,Object> result = new HashMap<>();
        try {
            String isIdentity;
            String checkType = map.get("checkType").toString();
            isIdentity = map.get("checkNo").toString();
            int count = 0;
            if(checkType.equals("USR_EMAIL")){//관리자 이메일
                count = userMapper.countByUsrId(isIdentity);
            }else if(checkType.equals("REP_EMAIL")){//대표 이메일
                count = userMapper.countByRepEmail(isIdentity);
            }else{//REG_NO : 사업자번호
                count = userMapper.conutByRegNo(isIdentity);
            }
            boolean isFlag = count > 0 ?  false: true ;
            result.put("data",isFlag);
            result.put("message", "SUCCESS");
        }catch (Exception e){
            result.put("message", "FAIL");
            //e.printStackTrace();
        }
        return result;
    }
    public HashMap<String,Object> joinCompanySave(HashMap<String,Object> map){
        HashMap<String,Object> result = new HashMap<>();
        try {
            String newComId =userMapper.getNewComId();
            HashMap<String,Object> userInfoMap = (HashMap<String, Object>) map.get("user");
            //3. tpa040m 데이터 insert 단건 map
            HashMap<String,Object> comInfoMap = (HashMap<String, Object>) map.get("company");
            List<HashMap<String,Object>> bizList = (List<HashMap<String, Object>>) map.get("bizList");
            comInfoMap.put("houseCd","100");
            comInfoMap.put("comId",newComId);
            comInfoMap.put("frstUsrId",userInfoMap.get("usrEmail").toString());
            comInfoMap.put("frstRgstDttm",Instant.now());
            comInfoMap.put("lstChgUsrId",userInfoMap.get("usrEmail").toString());
            comInfoMap.put("lstChgDttm",Instant.now());
            comInfoMap.put("aprvdDttm",Instant.now());
            int cnt = userMapper.joinCompanySave(comInfoMap);
            //4. tpa041d 데이터 insert (list) 임
            for(HashMap bizMap: bizList){
                bizMap.put("comId",newComId);
                bizMap.put("delYn","N");
                bizMap.put("frstUsrId",userInfoMap.get("usrEmail").toString());
                bizMap.put("lstChgUsrId",userInfoMap.get("usrEmail").toString());
                bizMap.put("frstRgstDttm",Instant.now());
                bizMap.put("lstChgDttm",Instant.now());
                userMapper.insertBizInfo(bizMap);
            }
            //1. fwuser 데이터 insert 단건 map
            //2. tpa050m 데이터 insert 단건 map
            Tpa050mForm tpa050mForm = new Tpa050mForm();
            tpa050mForm.setHouseCd("100");
            tpa050mForm.setAdmYn("Y");
            tpa050mForm.setUsrPw(userInfoMap.get("usrPw").toString());
            tpa050mForm.setComId(newComId);
            tpa050mForm.setUsrId(userInfoMap.get("usrEmail").toString());
            tpa050mForm.setUsrNm(userInfoMap.get("usrNm").toString());
            tpa050mForm.setUsrEmail(userInfoMap.get("usrEmail").toString());
            tpa050mForm.setUsrHhpNo(userInfoMap.get("usrHhpNo").toString());
            tpa050mForm.setUsrTelNo(userInfoMap.get("usrTelNo").toString());
            tpa050mForm.setUsrStCd("02"); // 회사 가입 시에도 기본 상태를 Suspended로 설정
            joinMemberShipSave(tpa050mForm);

            result.put("message", "SUCCESS");
        }catch (Exception e){
            result.put("message", "FAIL");
            e.printStackTrace();
        }
        return result;
    }
    public  HashMap<String,Object> bizList(HashMap<String,Object> param){
        HashMap<String,Object> result = new HashMap<>();
        try {
            List<HashMap<String,Object>> bizList = userMapper.selectBizlist(param);
            result.put("data",bizList);
            result.put("message", "SUCCESS");
        }catch (Exception e){
            result.put("message", "FAIL");
            e.printStackTrace();
        }
        return result;
    }

    public HashMap<String,Object> bizMasterList(HashMap<String,Object> param){
        HashMap<String,Object> result = new HashMap<>();
        try {
            // houseCd가 없거나 빈 문자열이면 기본값 사용
            if (param.get("houseCd") == null || param.get("houseCd").toString().trim().isEmpty()) {
                param.put("houseCd", "100");
            }
            // comCd가 없거나 빈 문자열이면 기본값 사용
            if (param.get("comCd") == null || param.get("comCd").toString().trim().isEmpty()) {
                param.put("comCd", "SLP01");
            }
            
            // 디버깅용 로그 추가
            System.out.println("=== UserService.bizMasterList 디버깅 ===");
            System.out.println("받은 param: " + param.toString());
            System.out.println("houseCd 값: " + param.get("houseCd"));
            System.out.println("comCd 값: " + param.get("comCd"));
            System.out.println("=====================================");
            
            List<HashMap<String,String>> bizList = companyMapper.allBizFldList(param);
            
            System.out.println("=== 쿼리 실행 결과 ===");
            System.out.println("bizList 크기: " + (bizList != null ? bizList.size() : "null"));
            if (bizList != null && !bizList.isEmpty()) {
                System.out.println("첫 번째 데이터: " + bizList.get(0).toString());
            }
            System.out.println("===================");
            
            result.put("data",bizList);
            result.put("message", "SUCCESS");
        }catch (Exception e){
            result.put("message", "FAIL");
            e.printStackTrace();
        }
        return result;
    }

    public  HashMap<String,Object> userInfo(String usrId , String houseCd ){
        HashMap<String,Object> result = new HashMap<>();
        try {
            List<HashMap<String,Object>> userInfo = userMapper.userInfo(usrId,houseCd);
            result.put("data",userInfo);
            result.put("message", "SUCCESS");
        }catch (Exception e){
            result.put("message", "FAIL");
            e.printStackTrace();
        }
        return result;
    }

    public  HashMap<String,Object> updateUserInfo(String usrId , String houseCd, String comId, String usrNm, String  usrHhpNo){
        HashMap<String,Object> result = new HashMap<>();
        try {

            userMapper.updateUserInfo(usrId,houseCd,comId,usrNm,usrHhpNo);
            result.put("message", "SUCCESS");
        }catch (Exception e){
            result.put("message", "FAIL");
            e.printStackTrace();
        }
        return result;
    }

    public  HashMap<String,Object> updateBizInfo(HashMap<String,Object> param){
        HashMap<String,Object> result = new HashMap<>();
        List<HashMap<String,Object>> bizList = (List<HashMap<String, Object>>) param.get("bizList");
        try {

            List<Tpa051d> etList = new ArrayList<>();
            for(HashMap<String,Object> bizMap: bizList){
                Tpa051d item = new Tpa051d();
                Tpa051dId id = new Tpa051dId();

                id.setHouseCd(bizMap.get("houseCd").toString());
                id.setUsrId(param.get("usrId").toString());
                id.setBizFldCd(bizMap.get("bizFldCd").toString());

                item.setId(id);
                item.setBizFldNm(bizMap.get("bizFldNm").toString());
                item.setDelYn((boolean)bizMap.get("isChecked") ? "N":"Y");

                item.setFrstUsrId(param.get("usrId").toString());
                item.setFrstRgstDttm(Instant.now());
                item.setLstChgUsrId(param.get("usrId").toString());
                item.setLstChgDttm(Instant.now());
                etList.add(item);
            }

            tpa051dRepository.saveAll(etList);

            //userMapper.updateUserInfo(usrId,houseCd,comId,usrNm,usrHhpNo);
            result.put("message", "SUCCESS");
        }catch (Exception e){
            result.put("message", "FAIL");
            e.printStackTrace();
        }
        return result;
    }


}
