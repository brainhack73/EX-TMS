package com.api.biz.tms.service;

import com.api.biz.tms.mapper.CarrierMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class CarrierService {
    
    private final CarrierMapper carrierMapper;
    
    /**
     * 운송사 목록 조회
     */
    public Map<String, Object> getCarrierList(Map<String, Object> params) {
        try {
            // 페이징 처리
            int page = Integer.parseInt(params.getOrDefault("page", "1").toString());
            int size = Integer.parseInt(params.getOrDefault("size", "10").toString());
            int offset = (page - 1) * size;
            
            // 목록 조회
            List<Map<String, Object>> list = carrierMapper.selectCarriers(
                (String) params.get("houseCd"),
                (String) params.get("comCd"),
                (String) params.get("trNm"),
                (String) params.get("trTpCd"),
                size,
                offset
            );
            
            // 총 개수 조회
            int totalCount = carrierMapper.countCarriers(
                (String) params.get("houseCd"),
                (String) params.get("comCd"),
                (String) params.get("trNm")
            );
            
            Map<String, Object> result = new HashMap<>();
            result.put("list", list);
            result.put("totalCount", totalCount);
            result.put("page", page);
            result.put("size", size);
            result.put("totalPages", (int) Math.ceil((double) totalCount / size));
            
            return result;
            
        } catch (Exception e) {
            log.error("운송사 목록 조회 중 오류 발생", e);
            throw new RuntimeException("운송사 목록 조회 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 운송사 상세 조회
     */
    public Map<String, Object> getCarrier(String trId) {
        try {
            return carrierMapper.selectCarrier(trId);
        } catch (Exception e) {
            log.error("운송사 상세 조회 중 오류 발생", e);
            throw new RuntimeException("운송사 상세 조회 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 운송사 등록
     */
    @Transactional
    public Map<String, Object> createCarrier(Map<String, Object> params) {
        try {
            // 필수 필드 검증
            validateCarrierParams(params);
            
            // 운송사 코드 자동 생성
            String trTpCd = generateCarrierCode();
            params.put("trTpCd", trTpCd);
            
            // 등록자 정보 설정
            params.put("frstUsrId", params.get("userId"));
            
            int result = carrierMapper.insertCarrier(params);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("affectedRows", result);
            response.put("trId", params.get("trId")); // 생성된 tr_id 반환
            response.put("trTpCd", trTpCd); // 생성된 운송사 코드 반환
            
            return response;
            
        } catch (Exception e) {
            log.error("운송사 등록 중 오류 발생", e);
            throw new RuntimeException("운송사 등록 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 운송사 수정
     */
    @Transactional
    public int updateCarrier(Map<String, Object> params) {
        try {
            // 필수 필드 검증
            validateCarrierParams(params);
            
            // 수정자 정보 설정
            params.put("lstChgUsrId", params.get("userId"));
            
            return carrierMapper.updateCarrier(params);
            
        } catch (Exception e) {
            log.error("운송사 수정 중 오류 발생", e);
            throw new RuntimeException("운송사 수정 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 운송사 삭제
     */
    @Transactional
    public int deleteCarrier(String trId, String userId) {
        try {
            return carrierMapper.deleteCarrier(trId, userId);
        } catch (Exception e) {
            log.error("운송사 삭제 중 오류 발생", e);
            throw new RuntimeException("운송사 삭제 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 운송사 코드 자동 생성
     */
    private String generateCarrierCode() {
        try {
            // 현재 날짜를 기준으로 코드 생성 (YYYYMMDD + 3자리 순번)
            String datePrefix = LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd"));
            
            // 해당 날짜의 기존 운송사 코드 개수 조회
            int count = carrierMapper.countCarriersByDate(datePrefix);
            
            // 3자리 순번 생성 (001부터 시작)
            String sequence = String.format("%03d", count + 1);
            
            return "TR" + datePrefix + sequence;
            
        } catch (Exception e) {
            log.error("운송사 코드 생성 중 오류 발생", e);
            // 오류 발생 시 타임스탬프 기반 코드 생성
            return "TR" + System.currentTimeMillis();
        }
    }
    
    /**
     * 운송사 등록/수정 시 필수 필드 검증
     */
    private void validateCarrierParams(Map<String, Object> params) {
        if (params.get("houseCd") == null || params.get("houseCd").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("HOUSE CODE는 필수입니다.");
        }
        if (params.get("comCd") == null || params.get("comCd").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("운영사 CODE는 필수입니다.");
        }
        if (params.get("comId") == null || params.get("comId").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("운송사 ID는 필수입니다.");
        }
        if (params.get("trNm") == null || params.get("trNm").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("운송사명은 필수입니다.");
        }
    }
}
