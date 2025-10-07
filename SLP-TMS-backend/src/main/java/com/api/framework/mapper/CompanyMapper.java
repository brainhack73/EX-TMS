package com.api.framework.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mapper
public interface CompanyMapper {
    List<HashMap<String,String>> getBizFldList();
    List<HashMap<String,Object>> initCompanyList();
    List<HashMap<String,Object>> selectCompanyList(Map<String,Object> map);
    HashMap<String,Object> selectCompanyDtl(Map<String,Object> map);
    List<HashMap<String,String>> selectCompanyDtlBizList(Map<String,Object> map);
    HashMap<String,Object> selectCompanyApprDtl(Map<String,Object> map);
    HashMap<String,Object> selectMngApprDtl(Map<String,Object> map);
    List<HashMap<String,String>> allBizFldList(Map<String,Object> map);
    int updateCompany(HashMap<String,Object> param);
    int updateUser(HashMap<String,Object> param);
    int deleteBizFld(HashMap<String,Object> param);
    List<HashMap<String,Object>>  memberIntiList(Map<String,Object> map);
    HashMap<String,Object>  companyInfo();
    int updateMemberStatus(HashMap<String,Object> param);
    HashMap<String,Object> getLoginUserInfo(String userId, String houseCd);
}
