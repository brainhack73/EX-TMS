package com.api.biz.tms.controller;

import com.api.biz.tms.service.VehicleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/tms/vehicle")
@RequiredArgsConstructor
public class VehicleController {
    
    private final VehicleService vehicleService;
    
    /**
     * 차량 목록 조회
     */
    @GetMapping("/list")
    public ResponseEntity<Map<String, Object>> getVehicleList(
            @RequestParam(required = false) String houseCd,
            @RequestParam(required = false) String comCd,
            @RequestParam(required = false) String comId,
            @RequestParam(required = false) String carRegNo,
            @RequestParam(required = false) String carStsCd,
            @RequestParam(required = false) String carTpCd,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        try {
            Map<String, Object> params = Map.of(
                "houseCd", houseCd != null ? houseCd : "",
                "comCd", comCd != null ? comCd : "",
                "comId", comId != null ? comId : "",
                "carRegNo", carRegNo != null ? carRegNo : "",
                "carStsCd", carStsCd != null ? carStsCd : "",
                "carTpCd", carTpCd != null ? carTpCd : "",
                "page", page,
                "size", size
            );
            
            Map<String, Object> result = vehicleService.getVehicleList(params);
            return ResponseEntity.ok(result);
            
        } catch (Exception e) {
            log.error("차량 목록 조회 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "차량 목록 조회 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 차량 상세 조회
     */
    @GetMapping("/{houseCd}/{comCd}/{comId}/{carId}")
    public ResponseEntity<Map<String, Object>> getVehicle(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String comId,
            @PathVariable String carId) {
        
        try {
            Map<String, Object> result = vehicleService.getVehicle(houseCd, comCd, comId, carId);
            return ResponseEntity.ok(result);
            
        } catch (Exception e) {
            log.error("차량 상세 조회 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "차량 상세 조회 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 차량 등록
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createVehicle(@RequestBody Map<String, Object> params) {
        try {
            int result = vehicleService.createVehicle(params);
            return ResponseEntity.ok(Map.of("success", true, "affectedRows", result));
            
        } catch (IllegalArgumentException e) {
            log.warn("차량 등록 검증 오류", e);
            return ResponseEntity.badRequest()
                .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("차량 등록 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "차량 등록 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 차량 수정
     */
    @PutMapping("/{houseCd}/{comCd}/{comId}/{carId}")
    public ResponseEntity<Map<String, Object>> updateVehicle(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String comId,
            @PathVariable String carId,
            @RequestBody Map<String, Object> params) {
        
        try {
            params.put("houseCd", houseCd);
            params.put("comCd", comCd);
            params.put("comId", comId);
            params.put("carId", carId);
            
            int result = vehicleService.updateVehicle(params);
            return ResponseEntity.ok(Map.of("success", true, "affectedRows", result));
            
        } catch (IllegalArgumentException e) {
            log.warn("차량 수정 검증 오류", e);
            return ResponseEntity.badRequest()
                .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("차량 수정 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "차량 수정 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 차량 삭제
     */
    @DeleteMapping("/{houseCd}/{comCd}/{comId}/{carId}")
    public ResponseEntity<Map<String, Object>> deleteVehicle(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String comId,
            @PathVariable String carId,
            @RequestParam String userId) {
        
        try {
            int result = vehicleService.deleteVehicle(houseCd, comCd, comId, carId, userId);
            return ResponseEntity.ok(Map.of("success", true, "affectedRows", result));
            
        } catch (Exception e) {
            log.error("차량 삭제 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "차량 삭제 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 차량 유지보수 이력 조회
     */
    @GetMapping("/{houseCd}/{comCd}/{comId}/{carId}/maintenance")
    public ResponseEntity<Map<String, Object>> getMaintenanceHistory(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String comId,
            @PathVariable String carId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        try {
            Map<String, Object> params = Map.of(
                "houseCd", houseCd,
                "comCd", comCd,
                "comId", comId,
                "carId", carId,
                "page", page,
                "size", size
            );
            
            Map<String, Object> result = vehicleService.getMaintenanceHistory(params);
            return ResponseEntity.ok(result);
            
        } catch (Exception e) {
            log.error("차량 유지보수 이력 조회 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "차량 유지보수 이력 조회 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 차량 기사 정보 조회
     */
    @GetMapping("/{houseCd}/{comCd}/{comId}/{carId}/driver")
    public ResponseEntity<List<Map<String, Object>>> getDriverInfo(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String comId,
            @PathVariable String carId) {
        
        try {
            List<Map<String, Object>> result = vehicleService.getDriverInfo(houseCd, comCd, comId, carId);
            return ResponseEntity.ok(result);
            
        } catch (Exception e) {
            log.error("차량 기사 정보 조회 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(List.of(Map.of("error", "차량 기사 정보 조회 중 오류가 발생했습니다.")));
        }
    }
}
