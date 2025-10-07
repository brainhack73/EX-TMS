package com.api.biz.tms.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface DispatchMapper {
    
    /**
     * 배차 목록 조회
     */
    List<Map<String, Object>> selectDispatches(@Param("houseCd") String houseCd,
                                              @Param("comCd") String comCd,
                                              @Param("comId") String comId,
                                              @Param("dsptchNo") String dsptchNo,
                                              @Param("carId") String carId,
                                              @Param("dsptchStsCd") String dsptchStsCd,
                                              @Param("startDate") String startDate,
                                              @Param("endDate") String endDate,
                                              @Param("limit") Integer limit,
                                              @Param("offset") Integer offset);
    
    /**
     * 배차 상세 조회
     */
    Map<String, Object> selectDispatch(@Param("houseCd") String houseCd,
                                      @Param("comCd") String comCd,
                                      @Param("comId") String comId,
                                      @Param("ordrNo") String ordrNo,
                                      @Param("clntId") String clntId,
                                      @Param("dsptchNo") String dsptchNo);
    
    /**
     * 배차 등록
     */
    int insertDispatch(Map<String, Object> params);
    
    /**
     * 배차 수정
     */
    int updateDispatch(Map<String, Object> params);
    
    /**
     * 배차 삭제
     */
    int deleteDispatch(@Param("houseCd") String houseCd,
                      @Param("comCd") String comCd,
                      @Param("comId") String comId,
                      @Param("ordrNo") String ordrNo,
                      @Param("clntId") String clntId,
                      @Param("dsptchNo") String dsptchNo,
                      @Param("lstChgUsrId") String lstChgUsrId);
    
    /**
     * 배차 총 개수 조회
     */
    int countDispatches(@Param("houseCd") String houseCd,
                       @Param("comCd") String comCd,
                       @Param("comId") String comId,
                       @Param("dsptchNo") String dsptchNo);
}
