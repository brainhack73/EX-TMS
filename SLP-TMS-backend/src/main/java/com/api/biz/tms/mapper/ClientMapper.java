package com.api.biz.tms.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ClientMapper {
    
    /**
     * 거래처 목록 조회
     */
    List<Map<String, Object>> selectClients(@Param("houseCd") String houseCd,
                                           @Param("comCd") String comCd,
                                           @Param("comId") String comId,
                                           @Param("clntNm") String clntNm,
                                           @Param("clntTpCd") String clntTpCd,
                                           @Param("clntStsCd") String clntStsCd,
                                           @Param("limit") Integer limit,
                                           @Param("offset") Integer offset);
    
    /**
     * 거래처 상세 조회
     */
    Map<String, Object> selectClient(@Param("houseCd") String houseCd,
                                    @Param("comCd") String comCd,
                                    @Param("comId") String comId,
                                    @Param("clntId") String clntId);
    
    /**
     * 거래처 등록
     */
    int insertClient(Map<String, Object> params);
    
    /**
     * 거래처 수정
     */
    int updateClient(Map<String, Object> params);
    
    /**
     * 거래처 삭제
     */
    int deleteClient(@Param("houseCd") String houseCd,
                    @Param("comCd") String comCd,
                    @Param("comId") String comId,
                    @Param("clntId") String clntId,
                    @Param("lstChgUsrId") String lstChgUsrId);
    
    /**
     * 거래처 총 개수 조회
     */
    int countClients(@Param("houseCd") String houseCd,
                    @Param("comCd") String comCd,
                    @Param("comId") String comId,
                    @Param("clntNm") String clntNm);
}
