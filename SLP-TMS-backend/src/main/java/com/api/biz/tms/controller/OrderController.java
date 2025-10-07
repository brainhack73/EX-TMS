package com.api.biz.tms.controller;

import com.api.biz.tms.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/tms/order")
@RequiredArgsConstructor
public class OrderController {
    
    private final OrderService orderService;
    
    /**
     * 주문 목록 조회
     */
    @GetMapping("/list")
    public ResponseEntity<Map<String, Object>> getOrderList(
            @RequestParam(required = false) String houseCd,
            @RequestParam(required = false) String comCd,
            @RequestParam(required = false) String comId,
            @RequestParam(required = false) String ordrNo,
            @RequestParam(required = false) String shprNm,
            @RequestParam(required = false) String ordrStatCd,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        try {
            Map<String, Object> params = Map.of(
                "houseCd", houseCd != null ? houseCd : "",
                "comCd", comCd != null ? comCd : "",
                "comId", comId != null ? comId : "",
                "ordrNo", ordrNo != null ? ordrNo : "",
                "shprNm", shprNm != null ? shprNm : "",
                "ordrStatCd", ordrStatCd != null ? ordrStatCd : "",
                "startDate", startDate != null ? startDate : "",
                "endDate", endDate != null ? endDate : "",
                "page", page,
                "size", size
            );
            
            Map<String, Object> result = orderService.getOrderList(params);
            return ResponseEntity.ok(result);
            
        } catch (Exception e) {
            log.error("주문 목록 조회 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "주문 목록 조회 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 주문 상세 조회
     */
    @GetMapping("/{houseCd}/{comCd}/{comId}/{clntId}/{ordrNo}")
    public ResponseEntity<Map<String, Object>> getOrder(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String comId,
            @PathVariable String clntId,
            @PathVariable String ordrNo) {
        
        try {
            Map<String, Object> result = orderService.getOrder(houseCd, comCd, comId, clntId, ordrNo);
            return ResponseEntity.ok(result);
            
        } catch (Exception e) {
            log.error("주문 상세 조회 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "주문 상세 조회 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 주문 화물 목록 조회
     */
    @GetMapping("/{houseCd}/{comCd}/{comId}/{ordrNo}/{clntId}/cargo")
    public ResponseEntity<List<Map<String, Object>>> getOrderCargo(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String comId,
            @PathVariable String ordrNo,
            @PathVariable String clntId) {
        
        try {
            List<Map<String, Object>> result = orderService.getOrderCargo(houseCd, comCd, comId, ordrNo, clntId);
            return ResponseEntity.ok(result);
            
        } catch (Exception e) {
            log.error("주문 화물 목록 조회 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(List.of(Map.of("error", "주문 화물 목록 조회 중 오류가 발생했습니다.")));
        }
    }
    
    /**
     * 주문 등록
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createOrder(@RequestBody Map<String, Object> params) {
        try {
            int result = orderService.createOrder(params);
            return ResponseEntity.ok(Map.of("success", true, "affectedRows", result));
            
        } catch (IllegalArgumentException e) {
            log.warn("주문 등록 검증 오류", e);
            return ResponseEntity.badRequest()
                .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("주문 등록 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "주문 등록 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 주문 수정
     */
    @PutMapping("/{houseCd}/{comCd}/{comId}/{clntId}/{ordrNo}")
    public ResponseEntity<Map<String, Object>> updateOrder(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String comId,
            @PathVariable String clntId,
            @PathVariable String ordrNo,
            @RequestBody Map<String, Object> params) {
        
        try {
            params.put("houseCd", houseCd);
            params.put("comCd", comCd);
            params.put("comId", comId);
            params.put("clntId", clntId);
            params.put("ordrNo", ordrNo);
            
            int result = orderService.updateOrder(params);
            return ResponseEntity.ok(Map.of("success", true, "affectedRows", result));
            
        } catch (IllegalArgumentException e) {
            log.warn("주문 수정 검증 오류", e);
            return ResponseEntity.badRequest()
                .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("주문 수정 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "주문 수정 중 오류가 발생했습니다."));
        }
    }
    
    /**
     * 주문 삭제
     */
    @DeleteMapping("/{houseCd}/{comCd}/{comId}/{clntId}/{ordrNo}")
    public ResponseEntity<Map<String, Object>> deleteOrder(
            @PathVariable String houseCd,
            @PathVariable String comCd,
            @PathVariable String comId,
            @PathVariable String clntId,
            @PathVariable String ordrNo,
            @RequestParam String userId) {
        
        try {
            int result = orderService.deleteOrder(houseCd, comCd, comId, clntId, ordrNo, userId);
            return ResponseEntity.ok(Map.of("success", true, "affectedRows", result));
            
        } catch (Exception e) {
            log.error("주문 삭제 API 오류", e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "주문 삭제 중 오류가 발생했습니다."));
        }
    }
}
