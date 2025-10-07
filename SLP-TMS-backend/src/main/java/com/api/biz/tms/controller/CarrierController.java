package com.api.biz.tms.controller;

import com.api.biz.tms.service.CarrierService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/tms/carrier")
@RequiredArgsConstructor
public class CarrierController {
    
    private final CarrierService carrierService;
    
    /**
     * 운송사 목록 조회
     */
    @GetMapping("/list")
    public ResponseEntity<Map<String, Object>> getCarrierList(
            @RequestParam(required = false) String houseCd,
            @RequestParam(required = false) String comCd,
            @RequestParam(required = false) String trNm,
            @RequestParam(required = false) String trTpCd,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        try {
            Map<String, Object> params = Map.of(
                "houseCd", houseCd != null ? houseCd : "",
                "comCd", comCd != null ? comCd : "",
                "trNm", trNm != null ? trNm : "",
                "trTpCd", trTpCd != null ? trTpCd : "",
                "page", page,
                "size", size
            );
            
            Map<String, Object> result = carrierService.getCarrierList(params);
            return ResponseEntity.ok(result);
            
        } catch (Exception e) {
            log.error("운송사 목록 조회 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "운송사 목록 조회 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 운송사 상세 조회
     */
    @GetMapping("/{trId}")
    public ResponseEntity<Map<String, Object>> getCarrier(@PathVariable String trId) {
        
        try {
            Map<String, Object> result = carrierService.getCarrier(trId);
            return ResponseEntity.ok(result);
            
        } catch (Exception e) {
            log.error("운송사 상세 조회 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "운송사 상세 조회 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 운송사 등록
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createCarrier(@RequestBody Map<String, Object> params) {
        try {
            Map<String, Object> result = carrierService.createCarrier(params);
            return ResponseEntity.ok(result);
            
        } catch (IllegalArgumentException e) {
            log.warn("운송사 등록 검증 오류", e);
            return ResponseEntity.badRequest()
                .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("운송사 등록 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "운송사 등록 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 운송사 수정
     */
    @PutMapping("/{trId}")
    public ResponseEntity<Map<String, Object>> updateCarrier(
            @PathVariable String trId,
            @RequestBody Map<String, Object> params) {
        
        try {
            params.put("trId", trId);
            
            int result = carrierService.updateCarrier(params);
            return ResponseEntity.ok(Map.of("success", true, "affectedRows", result));
            
        } catch (IllegalArgumentException e) {
            log.warn("운송사 수정 검증 오류", e);
            return ResponseEntity.badRequest()
                .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("운송사 수정 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "운송사 수정 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 운송사 삭제
     */
    @DeleteMapping("/{trId}")
    public ResponseEntity<Map<String, Object>> deleteCarrier(
            @PathVariable String trId,
            @RequestParam(required = false) String userId) {
        
        try {
            int result = carrierService.deleteCarrier(trId, userId);
            return ResponseEntity.ok(Map.of("success", true, "affectedRows", result));
            
        } catch (Exception e) {
            log.error("운송사 삭제 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "운송사 삭제 중 오류가 발생했습니다."));
        }
    }
}
