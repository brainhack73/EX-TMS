package com.api.biz.tms.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmergencyMapper {
    
    /**
     * 비상상황 목록 조회
     */
    List<Map<String, Object>> selectEmergencies(@Param("houseCd") String houseCd,
                                               @Param("comCd") String comCd,
                                               @Param("comId") String comId,
                                               @Param("emgncyTpCd") String emgncyTpCd,
                                               @Param("emergencyStsC") String emergencyStsC,
                                               @Param("startDate") String startDate,
                                               @Param("endDate") String endDate,
                                               @Param("limit") Integer limit,
                                               @Param("offset") Integer offset);
    
    /**
     * 비상상황 상세 조회
     */
    Map<String, Object> selectEmergency(@Param("houseCd") String houseCd,
                                       @Param("comCd") String comCd,
                                       @Param("ordrNo") String ordrNo,
                                       @Param("comId") String comId,
                                       @Param("dsptchNo") String dsptchNo,
                                       @Param("clntId") String clntId,
                                       @Param("emgncyNo") String emgncyNo);
    
    /**
     * 비상상황 등록
     */
    int insertEmergency(Map<String, Object> params);
    
    /**
     * 비상상황 수정
     */
    int updateEmergency(Map<String, Object> params);
    
    /**
     * 비상상황 삭제
     */
    int deleteEmergency(@Param("houseCd") String houseCd,
                       @Param("comCd") String comCd,
                       @Param("ordrNo") String ordrNo,
                       @Param("comId") String comId,
                       @Param("dsptchNo") String dsptchNo,
                       @Param("clntId") String clntId,
                       @Param("emgncyNo") String emgncyNo,
                       @Param("lstChgUsrId") String lstChgUsrId);
    
    /**
     * 비상상황 총 개수 조회
     */
    int countEmergencies(@Param("houseCd") String houseCd,
                        @Param("comCd") String comCd,
                        @Param("comId") String comId,
                        @Param("emgncyTpCd") String emgncyTpCd);
    
    /**
     * 운송상태 조회
     */
    List<Map<String, Object>> selectTransportStatus(@Param("houseCd") String houseCd,
                                                   @Param("comCd") String comCd,
                                                   @Param("comId") String comId,
                                                   @Param("ordrNo") String ordrNo,
                                                   @Param("dsptchNo") String dsptchNo);
}
