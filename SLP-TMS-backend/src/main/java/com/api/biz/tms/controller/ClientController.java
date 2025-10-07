package com.api.biz.tms.controller;

import com.api.biz.tms.service.ClientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/tms/client")
@RequiredArgsConstructor
public class ClientController {
    
    private final ClientService clientService;
    
    /**
     * 거래처 목록 조회
     */
    @GetMapping("/list")
    public ResponseEntity<Map<String, Object>> getClientList(
            @RequestParam(required = false) String houseCd,
            @RequestParam(required = false) String comCd,
            @RequestParam(required = false) String comId,
            @RequestParam(required = false) String clntNm,
            @RequestParam(required = false) String clntTpCd,
            @RequestParam(required = false) String clntStsCd,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        try {
            Map<String, Object> params = Map.of(
                "houseCd", houseCd != null ? houseCd : "",
                "comCd", comCd != null ? comCd : "",
                "comId", comId != null ? comId : "",
                "clntNm", clntNm != null ? clntNm : "",
                "clntTpCd", clntTpCd != null ? clntTpCd : "",
                "clntStsCd", clntStsCd != null ? clntStsCd : "",
                "page", page,
                "size", size
            );
            
            Map<String, Object> result = clientService.getClientList(params);
            return ResponseEntity.ok(result);
            
        } catch (Exception e) {
            log.error("거래처 목록 조회 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "거래처 목록 조회 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 거래처 상세 조회
     */
    @GetMapping("/{houseCd}/{comCd}/{comId}/{clntId}")
    public ResponseEntity<Map<String, Object>> getClient(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String comId,
            @PathVariable String clntId) {
        
        try {
            Map<String, Object> result = clientService.getClient(houseCd, comCd, comId, clntId);
            return ResponseEntity.ok(result);
            
        } catch (Exception e) {
            log.error("거래처 상세 조회 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "거래처 상세 조회 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 거래처 등록
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createClient(@RequestBody Map<String, Object> params) {
        try {
            int result = clientService.createClient(params);
            return ResponseEntity.ok(Map.of("success", true, "affectedRows", result));
            
        } catch (IllegalArgumentException e) {
            log.warn("거래처 등록 검증 오류", e);
            return ResponseEntity.badRequest()
                .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("거래처 등록 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "거래처 등록 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 거래처 수정
     */
    @PutMapping("/{houseCd}/{comCd}/{comId}/{clntId}")
    public ResponseEntity<Map<String, Object>> updateClient(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String comId,
            @PathVariable String clntId,
            @RequestBody Map<String, Object> params) {
        
        try {
            params.put("houseCd", houseCd);
            params.put("comCd", comCd);
            params.put("comId", comId);
            params.put("clntId", clntId);
            
            int result = clientService.updateClient(params);
            return ResponseEntity.ok(Map.of("success", true, "affectedRows", result));
            
        } catch (IllegalArgumentException e) {
            log.warn("거래처 수정 검증 오류", e);
            return ResponseEntity.badRequest()
                .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("거래처 수정 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "거래처 수정 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 거래처 삭제
     */
    @DeleteMapping("/{houseCd}/{comCd}/{comId}/{clntId}")
    public ResponseEntity<Map<String, Object>> deleteClient(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String comId,
            @PathVariable String clntId,
            @RequestParam String userId) {
        
        try {
            int result = clientService.deleteClient(houseCd, comCd, comId, clntId, userId);
            return ResponseEntity.ok(Map.of("success", true, "affectedRows", result));
            
        } catch (Exception e) {
            log.error("거래처 삭제 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "거래처 삭제 중 오류가 발생했습니다."));
        }
    }
}
