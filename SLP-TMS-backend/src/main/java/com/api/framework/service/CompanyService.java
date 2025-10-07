package com.api.framework.service;

import com.api.framework.entity.FwCommonCodeDtl;
import com.api.framework.mapper.CompanyMapper;
import com.api.framework.mapper.UserMapper;
import com.api.framework.repository.FwCommonCodeDtlRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyService {
    @Autowired
    private final CompanyMapper companyMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private final FwCommonCodeDtlRepository commonCodeDtlRepository;

    public HashMap<String, Object> initList(HashMap<String,Object>  param) {
        HashMap<String, Object> result = new HashMap<>();
        try {
            List<HashMap<String,String>> bizFldList = companyMapper.getBizFldList();
            List<HashMap<String,Object>> companyList = companyMapper.initCompanyList();
            result.put("bizFldList", bizFldList);
            result.put("companyList", companyList);
            result.put("message", "SUCCESS");
        } catch (Exception e) {
            result.put("message", "FAIL");
            e.printStackTrace();
        }

        return result;
    }
    public HashMap<String, Object> selectList(HashMap<String,Object>  param) {
        HashMap<String, Object> result = new HashMap<>();
        try {
            System.out.println(param.toString());
            List<HashMap<String,Object>> companyList = companyMapper.selectCompanyList(param);
            result.put("companyList", companyList);
            result.put("message", "SUCCESS");
        } catch (Exception e) {
            result.put("message", "FAIL");
            e.printStackTrace();
        }

        return result;
    }
    public HashMap<String, Object> mgtDtlList(HashMap<String,Object>  param) {
        HashMap<String, Object> result = new HashMap<>();
        try {
            List<HashMap<String,String>> bizFldList = companyMapper.selectCompanyDtlBizList(param);
            HashMap<String,Object> mgtDtlMap = companyMapper.selectCompanyDtl(param);
            result.put("bizFldList", bizFldList);
            result.put("mgtDtlMap", mgtDtlMap);
            result.put("message", "SUCCESS");
        } catch (Exception e) {
            result.put("message", "FAIL");
            e.printStackTrace();
        }
        return result;
    }
    public HashMap<String, Object> apprDtlList(HashMap<String,Object>  param) {
        HashMap<String, Object> result = new HashMap<>();
        try {
            //companyInfo
            HashMap<String,Object> companyInfo = companyMapper.selectCompanyApprDtl(param);
            //mngInfo
            HashMap<String,Object> mngInfo = companyMapper.selectMngApprDtl(param);
            //biz 041d 데이터
            List<HashMap<String,String>> bizFldList = companyMapper.selectCompanyDtlBizList(param);
            //biz 014d 데이터
            List<HashMap<String,String>> bizAllFldList = companyMapper.allBizFldList(param);
            result.put("companyInfo", companyInfo);
            result.put("mngInfo", mngInfo);
            result.put("bizFldList", bizFldList);
            result.put("bizAllFldList", bizAllFldList);
            result.put("message", "SUCCESS");
        } catch (Exception e) {
            result.put("message", "FAIL");
            e.printStackTrace();
        }
        return result;
    }
    public HashMap<String, Object> apprUpdate(HashMap<String,Object>  param) {
        HashMap<String, Object> result = new HashMap<>();
        try {
            //user update
            @SuppressWarnings("unchecked")
            HashMap<String,Object> userInfoMap = (HashMap<String, Object>) param.get("user");
            userInfoMap.put("lstChgUsrId", param.get("userId"));
            userInfoMap.put("lstChgDttm", Instant.now());
            companyMapper.updateUser(userInfoMap);
            //3. tpa040m 데이터 insert 단건 map

            //company update
            @SuppressWarnings("unchecked")
            HashMap<String,Object> comInfoMap = (HashMap<String, Object>) param.get("company");
            comInfoMap.put("lstChgUsrId", param.get("userId"));
            comInfoMap.put("lstChgDttm", Instant.now());
            companyMapper.updateCompany(comInfoMap);
            //biz리스트 all delete and insert
            companyMapper.deleteBizFld(comInfoMap);
            @SuppressWarnings("unchecked")
            List<HashMap<String,Object>> bizList = (List<HashMap<String, Object>>) param.get("bizList");
            for(HashMap<String,Object> bizMap: bizList){
                bizMap.put("houseCd",comInfoMap.get("houseCd"));
                bizMap.put("comId",comInfoMap.get("comId"));
                bizMap.put("delYn","N");
                bizMap.put("frstUsrId", param.get("userId"));
                bizMap.put("lstChgUsrId", param.get("userId"));
                bizMap.put("frstRgstDttm",Instant.now());
                bizMap.put("lstChgDttm",Instant.now());
                userMapper.insertBizInfo(bizMap);
            }
            result.put("message", "SUCCESS");
        } catch (Exception e) {
            result.put("message", "FAIL");
            e.printStackTrace();
        }
        return result;
    }
    public HashMap<String, Object> memberInitList(HashMap<String,Object>  param) {
        HashMap<String, Object> result = new HashMap<>();
        String houseCd = param.get("houseCd").toString();
        String comCd = param.get("comCd").toString();
        String userId = param.get("userId").toString();
        try {
            // 로그인한 사용자 정보 조회
            HashMap<String, Object> loginUserInfo = companyMapper.getLoginUserInfo(userId, houseCd);
            System.out.println("=== DEBUG: Login User Info ===");
            System.out.println("userId: " + userId);
            System.out.println("houseCd: " + houseCd);
            System.out.println("comCd: " + comCd);
            System.out.println("loginUserInfo: " + loginUserInfo);
            
            List<FwCommonCodeDtl>  codeList  =commonCodeDtlRepository.findByCodeGrpAndDelYnAndHouseCdAndComCdOrderByOrderSeq("usr_st_cd","N", houseCd, comCd);
            
            // 권한에 따른 파라미터 설정
            HashMap<String, Object> queryParam = new HashMap<>(param);
            
            // 포털 관리자 vs 회원사 관리자 구분
            boolean isPortal = isPortalAdmin(loginUserInfo, comCd);
            System.out.println("isPortalAdmin: " + isPortal);
            
            if (isPortal) {
                // 포털 관리자: 모든 사용자 조회
                queryParam.put("showAllUsers", true);
                queryParam.remove("userComId"); // 포털 관리자는 com_id 필터링 제거
                System.out.println("포털 관리자: 모든 사용자 조회");
            } else {
                // 회원사 관리자: 해당 회사의 사용자만 조회
                queryParam.put("showAllUsers", false);
                queryParam.put("userComId", loginUserInfo.get("comId"));
                // 회원사 관리자는 comCd 대신 userComId로 필터링
                queryParam.remove("comCd");
                System.out.println("회원사 관리자: userComId = " + loginUserInfo.get("comId") + "로 조회");
            }
            
            System.out.println("queryParam: " + queryParam);
            
            List<HashMap<String,Object>> memberList = companyMapper.memberIntiList(queryParam);
            result.put("codeList", codeList);
            result.put("memberList", memberList);
            result.put("userRole", isPortalAdmin(loginUserInfo, comCd) ? "PORTAL_ADMIN" : "COMPANY_ADMIN");
            result.put("message", "SUCCESS");
        } catch (Exception e) {
            result.put("message", "FAIL");
            e.printStackTrace();
        }

        return result;
    }
    
    // 포털 관리자 여부 판단
    private boolean isPortalAdmin(HashMap<String, Object> userInfo, String comCd) {
        String userComId = (String) userInfo.get("comId");
        String admYn = (String) userInfo.get("admYn");
        
        // comCd(현재 시스템의 comCd)와 사용자의 com_id가 동일하고 adm_yn이 'Y'이면 포털 관리자
        // 포털 관리자는 시스템 전체 관리자이므로 comCd와 동일한 com_id를 가져야 함
        return "Y".equals(admYn) && comCd.equals(userComId);
    }
    public HashMap<String, Object> memberSelectList(HashMap<String,Object>  param) {
        HashMap<String, Object> result = new HashMap<>();
        String houseCd = param.get("houseCd").toString();
        String comCd = param.get("comCd").toString();
        String userId = param.get("userId").toString();
        try {
            // 로그인한 사용자 정보 조회
            HashMap<String, Object> loginUserInfo = companyMapper.getLoginUserInfo(userId, houseCd);
            System.out.println("=== DEBUG: SelectList Login User Info ===");
            System.out.println("userId: " + userId);
            System.out.println("houseCd: " + houseCd);
            System.out.println("comCd: " + comCd);
            System.out.println("loginUserInfo: " + loginUserInfo);
            
            // 권한에 따른 파라미터 설정
            HashMap<String, Object> queryParam = new HashMap<>(param);
            
            // 포털 관리자 vs 회원사 관리자 구분
            boolean isPortal = isPortalAdmin(loginUserInfo, comCd);
            System.out.println("isPortalAdmin: " + isPortal);
            
            if (isPortal) {
                // 포털 관리자: 모든 사용자 조회
                queryParam.put("showAllUsers", true);
                queryParam.remove("userComId"); // 포털 관리자는 com_id 필터링 제거
                System.out.println("포털 관리자: 모든 사용자 조회");
            } else {
                // 회원사 관리자: 해당 회사의 사용자만 조회
                queryParam.put("showAllUsers", false);
                queryParam.put("userComId", loginUserInfo.get("comId"));
                // 회원사 관리자는 comCd 대신 userComId로 필터링
                queryParam.remove("comCd");
                System.out.println("회원사 관리자: userComId = " + loginUserInfo.get("comId") + "로 조회");
            }
            
            System.out.println("queryParam: " + queryParam);
            
            List<HashMap<String,Object>> memberList = companyMapper.memberIntiList(queryParam);
            result.put("memberList", memberList);
            result.put("userRole", isPortalAdmin(loginUserInfo, comCd) ? "PORTAL_ADMIN" : "COMPANY_ADMIN");
            result.put("message", "SUCCESS");
        } catch (Exception e) {
            result.put("message", "FAIL");
            e.printStackTrace();
        }

        return result;
    }


    public HashMap<String, Object> updateMemberStatus(HashMap<String,Object> param) {
        HashMap<String, Object> result = new HashMap<>();
        try {
            param.put("lstChgDttm", Instant.now());
            int updateCount = companyMapper.updateMemberStatus(param);
            
            if (updateCount > 0) {
                result.put("message", "SUCCESS");
                result.put("updateCount", updateCount);
            } else {
                result.put("message", "FAIL");
                result.put("updateCount", updateCount);
            }
        } catch (Exception e) {
            result.put("message", "FAIL");
            result.put("error", e.getMessage());
            e.printStackTrace();
        }
        return result;
    }

    public HashMap<String, Object> getCompany() {
        return companyMapper.companyInfo();
    }
}
