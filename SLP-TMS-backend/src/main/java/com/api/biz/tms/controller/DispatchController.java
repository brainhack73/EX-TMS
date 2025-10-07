package com.api.biz.tms.controller;

import com.api.biz.tms.service.DispatchService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/tms/dispatch")
@RequiredArgsConstructor
public class DispatchController {
    
    private final DispatchService dispatchService;
    
    /**
     * 배차 목록 조회
     */
    @GetMapping("/list")
    public ResponseEntity<Map<String, Object>> getDispatchList(
            @RequestParam(required = false) String houseCd,
            @RequestParam(required = false) String comCd,
            @RequestParam(required = false) String comId,
            @RequestParam(required = false) String dsptchNo,
            @RequestParam(required = false) String carId,
            @RequestParam(required = false) String dsptchStsCd,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        try {
            Map<String, Object> params = Map.of(
                "houseCd", houseCd != null ? houseCd : "",
                "comCd", comCd != null ? comCd : "",
                "comId", comId != null ? comId : "",
                "dsptchNo", dsptchNo != null ? dsptchNo : "",
                "carId", carId != null ? carId : "",
                "dsptchStsCd", dsptchStsCd != null ? dsptchStsCd : "",
                "startDate", startDate != null ? startDate : "",
                "endDate", endDate != null ? endDate : "",
                "page", page,
                "size", size
            );
            
            Map<String, Object> result = dispatchService.getDispatchList(params);
            return ResponseEntity.ok(result);
            
        } catch (Exception e) {
            log.error("배차 목록 조회 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "배차 목록 조회 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 배차 상세 조회
     */
    @GetMapping("/{houseCd}/{comCd}/{comId}/{ordrNo}/{clntId}/{dsptchNo}")
    public ResponseEntity<Map<String, Object>> getDispatch(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String comId,
            @PathVariable String ordrNo,
            @PathVariable String clntId,
            @PathVariable String dsptchNo) {
        
        try {
            Map<String, Object> result = dispatchService.getDispatch(houseCd, comCd, comId, ordrNo, clntId, dsptchNo);
            return ResponseEntity.ok(result);
            
        } catch (Exception e) {
            log.error("배차 상세 조회 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "배차 상세 조회 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 배차 등록
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createDispatch(@RequestBody Map<String, Object> params) {
        try {
            int result = dispatchService.createDispatch(params);
            return ResponseEntity.ok(Map.of("success", true, "affectedRows", result));
            
        } catch (IllegalArgumentException e) {
            log.warn("배차 등록 검증 오류", e);
            return ResponseEntity.badRequest()
                .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("배차 등록 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "배차 등록 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 배차 수정
     */
    @PutMapping("/{houseCd}/{comCd}/{comId}/{ordrNo}/{clntId}/{dsptchNo}")
    public ResponseEntity<Map<String, Object>> updateDispatch(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String comId,
            @PathVariable String ordrNo,
            @PathVariable String clntId,
            @PathVariable String dsptchNo,
            @RequestBody Map<String, Object> params) {
        
        try {
            params.put("houseCd", houseCd);
            params.put("comCd", comCd);
            params.put("comId", comId);
            params.put("ordrNo", ordrNo);
            params.put("clntId", clntId);
            params.put("dsptchNo", dsptchNo);
            
            int result = dispatchService.updateDispatch(params);
            return ResponseEntity.ok(Map.of("success", true, "affectedRows", result));
            
        } catch (IllegalArgumentException e) {
            log.warn("배차 수정 검증 오류", e);
            return ResponseEntity.badRequest()
                .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("배차 수정 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "배차 수정 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 배차 삭제
     */
    @DeleteMapping("/{houseCd}/{comCd}/{comId}/{ordrNo}/{clntId}/{dsptchNo}")
    public ResponseEntity<Map<String, Object>> deleteDispatch(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String comId,
            @PathVariable String ordrNo,
            @PathVariable String clntId,
            @PathVariable String dsptchNo,
            @RequestParam String userId) {
        
        try {
            int result = dispatchService.deleteDispatch(houseCd, comCd, comId, ordrNo, clntId, dsptchNo, userId);
            return ResponseEntity.ok(Map.of("success", true, "affectedRows", result));
            
        } catch (Exception e) {
            log.error("배차 삭제 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "배차 삭제 중 오류가 발생했습니다."));
        }
    }
}
