package com.api.biz.tms.service;

import com.api.biz.tms.mapper.OrderMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {
    
    private final OrderMapper orderMapper;
    
    /**
     * 주문 목록 조회
     */
    public Map<String, Object> getOrderList(Map<String, Object> params) {
        try {
            // 페이징 처리
            int page = Integer.parseInt(params.getOrDefault("page", "1").toString());
            int size = Integer.parseInt(params.getOrDefault("size", "10").toString());
            int offset = (page - 1) * size;
            
            // 목록 조회
            List<Map<String, Object>> list = orderMapper.selectOrders(
                (String) params.get("houseCd"),
                (String) params.get("comCd"),
                (String) params.get("comId"),
                (String) params.get("ordrNo"),
                (String) params.get("shprNm"),
                (String) params.get("ordrStatCd"),
                (String) params.get("startDate"),
                (String) params.get("endDate"),
                size,
                offset
            );
            
            // 총 개수 조회
            int totalCount = orderMapper.countOrders(
                (String) params.get("houseCd"),
                (String) params.get("comCd"),
                (String) params.get("comId"),
                (String) params.get("ordrNo")
            );
            
            Map<String, Object> result = new HashMap<>();
            result.put("list", list);
            result.put("totalCount", totalCount);
            result.put("page", page);
            result.put("size", size);
            result.put("totalPages", (int) Math.ceil((double) totalCount / size));
            
            return result;
            
        } catch (Exception e) {
            log.error("주문 목록 조회 중 오류 발생", e);
            throw new RuntimeException("주문 목록 조회 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 주문 상세 조회
     */
    public Map<String, Object> getOrder(String houseCd, String comCd, String comId, String clntId, String ordrNo) {
        try {
            return orderMapper.selectOrder(houseCd, comCd, comId, clntId, ordrNo);
        } catch (Exception e) {
            log.error("주문 상세 조회 중 오류 발생", e);
            throw new RuntimeException("주문 상세 조회 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 주문 화물 목록 조회
     */
    public List<Map<String, Object>> getOrderCargo(String houseCd, String comCd, String comId, String ordrNo, String clntId) {
        try {
            return orderMapper.selectOrderCargo(houseCd, comCd, comId, ordrNo, clntId);
        } catch (Exception e) {
            log.error("주문 화물 목록 조회 중 오류 발생", e);
            throw new RuntimeException("주문 화물 목록 조회 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 주문 등록
     */
    @Transactional
    public int createOrder(Map<String, Object> params) {
        try {
            // 필수 필드 검증
            validateOrderParams(params);
            
            // 접수번호 생성 (YYYYMMDD + 6자리 시퀀스)
            String ordrNo = generateOrderNumber();
            params.put("ordrNo", ordrNo);
            
            // 등록자 정보 설정
            params.put("frstUsrId", params.get("userId"));
            
            return orderMapper.insertOrder(params);
            
        } catch (Exception e) {
            log.error("주문 등록 중 오류 발생", e);
            throw new RuntimeException("주문 등록 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 주문 수정
     */
    @Transactional
    public int updateOrder(Map<String, Object> params) {
        try {
            // 필수 필드 검증
            validateOrderParams(params);
            
            // 수정자 정보 설정
            params.put("lstChgUsrId", params.get("userId"));
            
            return orderMapper.updateOrder(params);
            
        } catch (Exception e) {
            log.error("주문 수정 중 오류 발생", e);
            throw new RuntimeException("주문 수정 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 주문 삭제
     */
    @Transactional
    public int deleteOrder(String houseCd, String comCd, String comId, String clntId, String ordrNo, String userId) {
        try {
            return orderMapper.deleteOrder(houseCd, comCd, comId, clntId, ordrNo, userId);
        } catch (Exception e) {
            log.error("주문 삭제 중 오류 발생", e);
            throw new RuntimeException("주문 삭제 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 주문 등록/수정 시 필수 필드 검증
     */
    private void validateOrderParams(Map<String, Object> params) {
        if (params.get("houseCd") == null || params.get("houseCd").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("HOUSE CODE는 필수입니다.");
        }
        if (params.get("comCd") == null || params.get("comCd").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("운영사 CODE는 필수입니다.");
        }
        if (params.get("comId") == null || params.get("comId").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("운송사 ID는 필수입니다.");
        }
        if (params.get("clntId") == null || params.get("clntId").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("거래처 ID는 필수입니다.");
        }
        if (params.get("ordrOrgnAddr") == null || params.get("ordrOrgnAddr").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("상차지는 필수입니다.");
        }
        if (params.get("ordrDestAddr") == null || params.get("ordrDestAddr").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("하차지는 필수입니다.");
        }
    }
    
    /**
     * 접수번호 생성
     */
    private String generateOrderNumber() {
        String dateStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        // 실제 구현에서는 시퀀스나 카운터를 사용해야 함
        String sequence = String.format("%06d", System.currentTimeMillis() % 1000000);
        return dateStr + sequence;
    }
}
