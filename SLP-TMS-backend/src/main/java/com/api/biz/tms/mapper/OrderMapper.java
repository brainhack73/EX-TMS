package com.api.biz.tms.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface OrderMapper {
    
    /**
     * 주문 목록 조회
     */
    List<Map<String, Object>> selectOrders(@Param("houseCd") String houseCd,
                                          @Param("comCd") String comCd,
                                          @Param("comId") String comId,
                                          @Param("ordrNo") String ordrNo,
                                          @Param("shprNm") String shprNm,
                                          @Param("ordrStatCd") String ordrStatCd,
                                          @Param("startDate") String startDate,
                                          @Param("endDate") String endDate,
                                          @Param("limit") Integer limit,
                                          @Param("offset") Integer offset);
    
    /**
     * 주문 상세 조회
     */
    Map<String, Object> selectOrder(@Param("houseCd") String houseCd,
                                   @Param("comCd") String comCd,
                                   @Param("comId") String comId,
                                   @Param("clntId") String clntId,
                                   @Param("ordrNo") String ordrNo);
    
    /**
     * 주문 화물 목록 조회
     */
    List<Map<String, Object>> selectOrderCargo(@Param("houseCd") String houseCd,
                                              @Param("comCd") String comCd,
                                              @Param("comId") String comId,
                                              @Param("ordrNo") String ordrNo,
                                              @Param("clntId") String clntId);
    
    /**
     * 주문 등록
     */
    int insertOrder(Map<String, Object> params);
    
    /**
     * 주문 수정
     */
    int updateOrder(Map<String, Object> params);
    
    /**
     * 주문 삭제
     */
    int deleteOrder(@Param("houseCd") String houseCd,
                   @Param("comCd") String comCd,
                   @Param("comId") String comId,
                   @Param("clntId") String clntId,
                   @Param("ordrNo") String ordrNo,
                   @Param("lstChgUsrId") String lstChgUsrId);
    
    /**
     * 주문 총 개수 조회
     */
    int countOrders(@Param("houseCd") String houseCd,
                   @Param("comCd") String comCd,
                   @Param("comId") String comId,
                   @Param("ordrNo") String ordrNo);
}
