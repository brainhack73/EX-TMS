
package com.api.framework.mapper;

import com.api.utils.mybatis.aliases.CHashMap;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface UserMapper {
    HashMap<String,Object> selectByUsrIdAndUsrNm(String usrId, String usrNm);
    HashMap<String,Object> selectByUsrId(String usrId, String houseCd, String comId);
    int updateLoginCntInit(String usrId);
    int updateLoginCnt(String usrId);
    int countByUsrId(String usrId);
    int countByRepEmail(String email);
    int conutByRegNo(String regNo);
    String getNewComId();
    int joinCompanySave(HashMap<String,Object> param);
    int insertBizInfo(HashMap<String,Object> param);
    List<HashMap<String,Object>> selectBizlist(HashMap<String,Object> param);
    int updatePw(String usrId,String newPw);
    int updatePwTpa050m(String usrId,String newPw);
    String selectPw(String usrId);
    List<HashMap<String,Object>> userInfo(String usrId, String houseCd);
    int updateUserInfo (String usrId, String houseCd, String comId, String usrNm, String usrHhpNo);
}