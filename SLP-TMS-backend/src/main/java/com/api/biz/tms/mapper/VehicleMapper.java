package com.api.biz.tms.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface VehicleMapper {
    
    /**
     * 차량 목록 조회
     */
    List<Map<String, Object>> selectVehicles(@Param("houseCd") String houseCd,
                                            @Param("comCd") String comCd,
                                            @Param("comId") String comId,
                                            @Param("carRegNo") String carRegNo,
                                            @Param("carStsCd") String carStsCd,
                                            @Param("carTpCd") String carTpCd,
                                            @Param("limit") Integer limit,
                                            @Param("offset") Integer offset);
    
    /**
     * 차량 상세 조회
     */
    Map<String, Object> selectVehicle(@Param("houseCd") String houseCd,
                                     @Param("comCd") String comCd,
                                     @Param("comId") String comId,
                                     @Param("carId") String carId);
    
    /**
     * 차량 등록
     */
    int insertVehicle(Map<String, Object> params);
    
    /**
     * 차량 수정
     */
    int updateVehicle(Map<String, Object> params);
    
    /**
     * 차량 삭제
     */
    int deleteVehicle(@Param("houseCd") String houseCd,
                     @Param("comCd") String comCd,
                     @Param("comId") String comId,
                     @Param("carId") String carId,
                     @Param("lstChgUsrId") String lstChgUsrId);
    
    /**
     * 차량 총 개수 조회
     */
    int countVehicles(@Param("houseCd") String houseCd,
                     @Param("comCd") String comCd,
                     @Param("comId") String comId,
                     @Param("carRegNo") String carRegNo);
    
    /**
     * 차량 유지보수 이력 조회
     */
    List<Map<String, Object>> selectMaintenanceHistory(@Param("houseCd") String houseCd,
                                                       @Param("comCd") String comCd,
                                                       @Param("comId") String comId,
                                                       @Param("carId") String carId,
                                                       @Param("limit") Integer limit,
                                                       @Param("offset") Integer offset);
    
    /**
     * 차량 기사 정보 조회
     */
    List<Map<String, Object>> selectDriverInfo(@Param("houseCd") String houseCd,
                                              @Param("comCd") String comCd,
                                              @Param("comId") String comId,
                                              @Param("carId") String carId);
}
