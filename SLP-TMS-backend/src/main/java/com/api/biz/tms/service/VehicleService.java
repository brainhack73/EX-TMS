package com.api.biz.tms.service;

import com.api.biz.tms.mapper.VehicleMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class VehicleService {
    
    private final VehicleMapper vehicleMapper;
    
    /**
     * 차량 목록 조회
     */
    public Map<String, Object> getVehicleList(Map<String, Object> params) {
        try {
            // 페이징 처리
            int page = Integer.parseInt(params.getOrDefault("page", "1").toString());
            int size = Integer.parseInt(params.getOrDefault("size", "10").toString());
            int offset = (page - 1) * size;
            
            // 목록 조회
            List<Map<String, Object>> list = vehicleMapper.selectVehicles(
                (String) params.get("houseCd"),
                (String) params.get("comCd"),
                (String) params.get("comId"),
                (String) params.get("carRegNo"),
                (String) params.get("carStsCd"),
                (String) params.get("carTpCd"),
                size,
                offset
            );
            
            // 총 개수 조회
            int totalCount = vehicleMapper.countVehicles(
                (String) params.get("houseCd"),
                (String) params.get("comCd"),
                (String) params.get("comId"),
                (String) params.get("carRegNo")
            );
            
            Map<String, Object> result = new HashMap<>();
            result.put("list", list);
            result.put("totalCount", totalCount);
            result.put("page", page);
            result.put("size", size);
            result.put("totalPages", (int) Math.ceil((double) totalCount / size));
            
            return result;
            
        } catch (Exception e) {
            log.error("차량 목록 조회 중 오류 발생", e);
            throw new RuntimeException("차량 목록 조회 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 차량 상세 조회
     */
    public Map<String, Object> getVehicle(String houseCd, String comCd, String comId, String carId) {
        try {
            return vehicleMapper.selectVehicle(houseCd, comCd, comId, carId);
        } catch (Exception e) {
            log.error("차량 상세 조회 중 오류 발생", e);
            throw new RuntimeException("차량 상세 조회 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 차량 등록
     */
    @Transactional
    public int createVehicle(Map<String, Object> params) {
        try {
            // 필수 필드 검증
            validateVehicleParams(params);
            
            // 등록자 정보 설정
            params.put("frstUsrId", params.get("userId"));
            
            return vehicleMapper.insertVehicle(params);
            
        } catch (Exception e) {
            log.error("차량 등록 중 오류 발생", e);
            throw new RuntimeException("차량 등록 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 차량 수정
     */
    @Transactional
    public int updateVehicle(Map<String, Object> params) {
        try {
            // 필수 필드 검증
            validateVehicleParams(params);
            
            // 수정자 정보 설정
            params.put("lstChgUsrId", params.get("userId"));
            
            return vehicleMapper.updateVehicle(params);
            
        } catch (Exception e) {
            log.error("차량 수정 중 오류 발생", e);
            throw new RuntimeException("차량 수정 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 차량 삭제
     */
    @Transactional
    public int deleteVehicle(String houseCd, String comCd, String comId, String carId, String userId) {
        try {
            return vehicleMapper.deleteVehicle(houseCd, comCd, comId, carId, userId);
        } catch (Exception e) {
            log.error("차량 삭제 중 오류 발생", e);
            throw new RuntimeException("차량 삭제 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 차량 유지보수 이력 조회
     */
    public Map<String, Object> getMaintenanceHistory(Map<String, Object> params) {
        try {
            // 페이징 처리
            int page = Integer.parseInt(params.getOrDefault("page", "1").toString());
            int size = Integer.parseInt(params.getOrDefault("size", "10").toString());
            int offset = (page - 1) * size;
            
            // 목록 조회
            List<Map<String, Object>> list = vehicleMapper.selectMaintenanceHistory(
                (String) params.get("houseCd"),
                (String) params.get("comCd"),
                (String) params.get("comId"),
                (String) params.get("carId"),
                size,
                offset
            );
            
            Map<String, Object> result = new HashMap<>();
            result.put("list", list);
            result.put("page", page);
            result.put("size", size);
            
            return result;
            
        } catch (Exception e) {
            log.error("차량 유지보수 이력 조회 중 오류 발생", e);
            throw new RuntimeException("차량 유지보수 이력 조회 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 차량 기사 정보 조회
     */
    public List<Map<String, Object>> getDriverInfo(String houseCd, String comCd, String comId, String carId) {
        try {
            return vehicleMapper.selectDriverInfo(houseCd, comCd, comId, carId);
        } catch (Exception e) {
            log.error("차량 기사 정보 조회 중 오류 발생", e);
            throw new RuntimeException("차량 기사 정보 조회 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 차량 등록/수정 시 필수 필드 검증
     */
    private void validateVehicleParams(Map<String, Object> params) {
        if (params.get("houseCd") == null || params.get("houseCd").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("HOUSE CODE는 필수입니다.");
        }
        if (params.get("comCd") == null || params.get("comCd").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("운영사 CODE는 필수입니다.");
        }
        if (params.get("comId") == null || params.get("comId").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("운송사 ID는 필수입니다.");
        }
        if (params.get("carId") == null || params.get("carId").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("차량 ID는 필수입니다.");
        }
        if (params.get("carRegNo") == null || params.get("carRegNo").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("차량번호는 필수입니다.");
        }
    }
}
