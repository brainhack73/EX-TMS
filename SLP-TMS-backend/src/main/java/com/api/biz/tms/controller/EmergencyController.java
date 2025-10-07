package com.api.biz.tms.controller;

import com.api.biz.tms.service.EmergencyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/tms/emergency")
@RequiredArgsConstructor
public class EmergencyController {
    
    private final EmergencyService emergencyService;
    
    /**
     * 비상상황 목록 조회
     */
    @GetMapping("/list")
    public ResponseEntity<Map<String, Object>> getEmergencyList(
            @RequestParam(required = false) String houseCd,
            @RequestParam(required = false) String comCd,
            @RequestParam(required = false) String comId,
            @RequestParam(required = false) String emgncyTpCd,
            @RequestParam(required = false) String emergencyStsC,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        try {
            Map<String, Object> params = Map.of(
                "houseCd", houseCd != null ? houseCd : "",
                "comCd", comCd != null ? comCd : "",
                "comId", comId != null ? comId : "",
                "emgncyTpCd", emgncyTpCd != null ? emgncyTpCd : "",
                "emergencyStsC", emergencyStsC != null ? emergencyStsC : "",
                "startDate", startDate != null ? startDate : "",
                "endDate", endDate != null ? endDate : "",
                "page", page,
                "size", size
            );
            
            Map<String, Object> result = emergencyService.getEmergencyList(params);
            return ResponseEntity.ok(result);
            
        } catch (Exception e) {
            log.error("비상상황 목록 조회 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "비상상황 목록 조회 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 비상상황 상세 조회
     */
    @GetMapping("/{houseCd}/{comCd}/{ordrNo}/{comId}/{dsptchNo}/{clntId}/{emgncyNo}")
    public ResponseEntity<Map<String, Object>> getEmergency(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String ordrNo,
            @PathVariable String comId,
            @PathVariable String dsptchNo,
            @PathVariable String clntId,
            @PathVariable String emgncyNo) {
        
        try {
            Map<String, Object> result = emergencyService.getEmergency(houseCd, comCd, ordrNo, comId, dsptchNo, clntId, emgncyNo);
            return ResponseEntity.ok(result);
            
        } catch (Exception e) {
            log.error("비상상황 상세 조회 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "비상상황 상세 조회 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 비상상황 등록
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createEmergency(@RequestBody Map<String, Object> params) {
        try {
            int result = emergencyService.createEmergency(params);
            return ResponseEntity.ok(Map.of("success", true, "affectedRows", result));
            
        } catch (IllegalArgumentException e) {
            log.warn("비상상황 등록 검증 오류", e);
            return ResponseEntity.badRequest()
                .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("비상상황 등록 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "비상상황 등록 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 비상상황 수정
     */
    @PutMapping("/{houseCd}/{comCd}/{ordrNo}/{comId}/{dsptchNo}/{clntId}/{emgncyNo}")
    public ResponseEntity<Map<String, Object>> updateEmergency(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String ordrNo,
            @PathVariable String comId,
            @PathVariable String dsptchNo,
            @PathVariable String clntId,
            @PathVariable String emgncyNo,
            @RequestBody Map<String, Object> params) {
        
        try {
            params.put("houseCd", houseCd);
            params.put("comCd", comCd);
            params.put("ordrNo", ordrNo);
            params.put("comId", comId);
            params.put("dsptchNo", dsptchNo);
            params.put("clntId", clntId);
            params.put("emgncyNo", emgncyNo);
            
            int result = emergencyService.updateEmergency(params);
            return ResponseEntity.ok(Map.of("success", true, "affectedRows", result));
            
        } catch (IllegalArgumentException e) {
            log.warn("비상상황 수정 검증 오류", e);
            return ResponseEntity.badRequest()
                .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("비상상황 수정 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "비상상황 수정 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 비상상황 삭제
     */
    @DeleteMapping("/{houseCd}/{comCd}/{ordrNo}/{comId}/{dsptchNo}/{clntId}/{emgncyNo}")
    public ResponseEntity<Map<String, Object>> deleteEmergency(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String ordrNo,
            @PathVariable String comId,
            @PathVariable String dsptchNo,
            @PathVariable String clntId,
            @PathVariable String emgncyNo,
            @RequestParam String userId) {
        
        try {
            int result = emergencyService.deleteEmergency(houseCd, comCd, ordrNo, comId, dsptchNo, clntId, emgncyNo, userId);
            return ResponseEntity.ok(Map.of("success", true, "affectedRows", result));
            
        } catch (Exception e) {
            log.error("비상상황 삭제 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "비상상황 삭제 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 운송상태 조회
     */
    @GetMapping("/{houseCd}/{comCd}/{comId}/{ordrNo}/{dsptchNo}/transport-status")
    public ResponseEntity<List<Map<String, Object>>> getTransportStatus(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String comId,
            @PathVariable String ordrNo,
            @PathVariable String dsptchNo) {
        
        try {
            List<Map<String, Object>> result = emergencyService.getTransportStatus(houseCd, comCd, comId, ordrNo, dsptchNo);
            return ResponseEntity.ok(result);
            
        } catch (Exception e) {
            log.error("운송상태 조회 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(List.of(Map.of("error", "운송상태 조회 중 오류가 발생했습니다.")));
        }
    }
}
