package com.api.biz.tms.service;

import com.api.biz.tms.mapper.DispatchMapper;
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
public class DispatchService {
    
    private final DispatchMapper dispatchMapper;
    
    /**
     * 배차 목록 조회
     */
    public Map<String, Object> getDispatchList(Map<String, Object> params) {
        try {
            // 페이징 처리
            int page = Integer.parseInt(params.getOrDefault("page", "1").toString());
            int size = Integer.parseInt(params.getOrDefault("size", "10").toString());
            int offset = (page - 1) * size;
            
            // 목록 조회
            List<Map<String, Object>> list = dispatchMapper.selectDispatches(
                (String) params.get("houseCd"),
                (String) params.get("comCd"),
                (String) params.get("comId"),
                (String) params.get("dsptchNo"),
                (String) params.get("carId"),
                (String) params.get("dsptchStsCd"),
                (String) params.get("startDate"),
                (String) params.get("endDate"),
                size,
                offset
            );
            
            // 총 개수 조회
            int totalCount = dispatchMapper.countDispatches(
                (String) params.get("houseCd"),
                (String) params.get("comCd"),
                (String) params.get("comId"),
                (String) params.get("dsptchNo")
            );
            
            Map<String, Object> result = new HashMap<>();
            result.put("list", list);
            result.put("totalCount", totalCount);
            result.put("page", page);
            result.put("size", size);
            result.put("totalPages", (int) Math.ceil((double) totalCount / size));
            
            return result;
            
        } catch (Exception e) {
            log.error("배차 목록 조회 중 오류 발생", e);
            throw new RuntimeException("배차 목록 조회 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 배차 상세 조회
     */
    public Map<String, Object> getDispatch(String houseCd, String comCd, String comId, String ordrNo, String clntId, String dsptchNo) {
        try {
            return dispatchMapper.selectDispatch(houseCd, comCd, comId, ordrNo, clntId, dsptchNo);
        } catch (Exception e) {
            log.error("배차 상세 조회 중 오류 발생", e);
            throw new RuntimeException("배차 상세 조회 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 배차 등록
     */
    @Transactional
    public int createDispatch(Map<String, Object> params) {
        try {
            // 필수 필드 검증
            validateDispatchParams(params);
            
            // 배차번호 생성
            String dsptchNo = generateDispatchNumber();
            params.put("dsptchNo", dsptchNo);
            
            // 등록자 정보 설정
            params.put("frstUsrId", params.get("userId"));
            
            return dispatchMapper.insertDispatch(params);
            
        } catch (Exception e) {
            log.error("배차 등록 중 오류 발생", e);
            throw new RuntimeException("배차 등록 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 배차 수정
     */
    @Transactional
    public int updateDispatch(Map<String, Object> params) {
        try {
            // 필수 필드 검증
            validateDispatchParams(params);
            
            // 수정자 정보 설정
            params.put("lstChgUsrId", params.get("userId"));
            
            return dispatchMapper.updateDispatch(params);
            
        } catch (Exception e) {
            log.error("배차 수정 중 오류 발생", e);
            throw new RuntimeException("배차 수정 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 배차 삭제
     */
    @Transactional
    public int deleteDispatch(String houseCd, String comCd, String comId, String ordrNo, String clntId, String dsptchNo, String userId) {
        try {
            return dispatchMapper.deleteDispatch(houseCd, comCd, comId, ordrNo, clntId, dsptchNo, userId);
        } catch (Exception e) {
            log.error("배차 삭제 중 오류 발생", e);
            throw new RuntimeException("배차 삭제 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 배차 등록/수정 시 필수 필드 검증
     */
    private void validateDispatchParams(Map<String, Object> params) {
        if (params.get("houseCd") == null || params.get("houseCd").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("HOUSE CODE는 필수입니다.");
        }
        if (params.get("comCd") == null || params.get("comCd").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("운영사 CODE는 필수입니다.");
        }
        if (params.get("comId") == null || params.get("comId").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("운송사 ID는 필수입니다.");
        }
        if (params.get("ordrNo") == null || params.get("ordrNo").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("접수번호는 필수입니다.");
        }
        if (params.get("clntId") == null || params.get("clntId").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("거래처 ID는 필수입니다.");
        }
        if (params.get("carId") == null || params.get("carId").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("차량 ID는 필수입니다.");
        }
        if (params.get("driverName") == null || params.get("driverName").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("기사이름은 필수입니다.");
        }
        if (params.get("driverPhone") == null || params.get("driverPhone").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("기사전화번호는 필수입니다.");
        }
    }
    
    /**
     * 배차번호 생성
     */
    private String generateDispatchNumber() {
        String dateStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        // 실제 구현에서는 시퀀스나 카운터를 사용해야 함
        String sequence = String.format("%06d", System.currentTimeMillis() % 1000000);
        return "DSP" + dateStr + sequence;
    }
}
