package com.api.biz.tms.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface CarrierMapper {
    
    /**
     * 운송사 목록 조회
     */
    List<Map<String, Object>> selectCarriers(@Param("houseCd") String houseCd,
                                            @Param("comCd") String comCd,
                                            @Param("trNm") String trNm,
                                            @Param("trTpCd") String trTpCd,
                                            @Param("limit") Integer limit,
                                            @Param("offset") Integer offset);
    
    /**
     * 운송사 상세 조회
     */
    Map<String, Object> selectCarrier(@Param("trId") String trId);
    
    /**
     * 운송사 등록
     */
    int insertCarrier(Map<String, Object> params);
    
    /**
     * 운송사 수정
     */
    int updateCarrier(Map<String, Object> params);
    
    /**
     * 운송사 삭제
     */
    int deleteCarrier(@Param("trId") String trId,
                     @Param("lstChgUsrId") String lstChgUsrId);
    
    /**
     * 운송사 총 개수 조회
     */
    int countCarriers(@Param("houseCd") String houseCd,
                     @Param("comCd") String comCd,
                     @Param("trNm") String trNm);
    
    /**
     * 특정 날짜의 운송사 개수 조회 (코드 생성용)
     */
    int countCarriersByDate(@Param("datePrefix") String datePrefix);
}
