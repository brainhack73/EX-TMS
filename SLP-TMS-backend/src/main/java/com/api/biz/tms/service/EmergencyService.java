package com.api.biz.tms.service;

import com.api.biz.tms.mapper.EmergencyMapper;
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
public class EmergencyService {
    
    private final EmergencyMapper emergencyMapper;
    
    /**
     * 비상상황 목록 조회
     */
    public Map<String, Object> getEmergencyList(Map<String, Object> params) {
        try {
            // 페이징 처리
            int page = Integer.parseInt(params.getOrDefault("page", "1").toString());
            int size = Integer.parseInt(params.getOrDefault("size", "10").toString());
            int offset = (page - 1) * size;
            
            // 목록 조회
            List<Map<String, Object>> list = emergencyMapper.selectEmergencies(
                (String) params.get("houseCd"),
                (String) params.get("comCd"),
                (String) params.get("comId"),
                (String) params.get("emgncyTpCd"),
                (String) params.get("emergencyStsC"),
                (String) params.get("startDate"),
                (String) params.get("endDate"),
                size,
                offset
            );
            
            // 총 개수 조회
            int totalCount = emergencyMapper.countEmergencies(
                (String) params.get("houseCd"),
                (String) params.get("comCd"),
                (String) params.get("comId"),
                (String) params.get("emgncyTpCd")
            );
            
            Map<String, Object> result = new HashMap<>();
            result.put("list", list);
            result.put("totalCount", totalCount);
            result.put("page", page);
            result.put("size", size);
            result.put("totalPages", (int) Math.ceil((double) totalCount / size));
            
            return result;
            
        } catch (Exception e) {
            log.error("비상상황 목록 조회 중 오류 발생", e);
            throw new RuntimeException("비상상황 목록 조회 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 비상상황 상세 조회
     */
    public Map<String, Object> getEmergency(String houseCd, String comCd, String ordrNo, String comId, String dsptchNo, String clntId, String emgncyNo) {
        try {
            return emergencyMapper.selectEmergency(houseCd, comCd, ordrNo, comId, dsptchNo, clntId, emgncyNo);
        } catch (Exception e) {
            log.error("비상상황 상세 조회 중 오류 발생", e);
            throw new RuntimeException("비상상황 상세 조회 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 비상상황 등록
     */
    @Transactional
    public int createEmergency(Map<String, Object> params) {
        try {
            // 필수 필드 검증
            validateEmergencyParams(params);
            
            // 비상상황 번호 생성
            String emgncyNo = generateEmergencyNumber();
            params.put("emgncyNo", emgncyNo);
            
            // 등록자 정보 설정
            params.put("frstUsrId", params.get("userId"));
            
            return emergencyMapper.insertEmergency(params);
            
        } catch (Exception e) {
            log.error("비상상황 등록 중 오류 발생", e);
            throw new RuntimeException("비상상황 등록 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 비상상황 수정
     */
    @Transactional
    public int updateEmergency(Map<String, Object> params) {
        try {
            // 필수 필드 검증
            validateEmergencyParams(params);
            
            // 수정자 정보 설정
            params.put("lstChgUsrId", params.get("userId"));
            
            return emergencyMapper.updateEmergency(params);
            
        } catch (Exception e) {
            log.error("비상상황 수정 중 오류 발생", e);
            throw new RuntimeException("비상상황 수정 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 비상상황 삭제
     */
    @Transactional
    public int deleteEmergency(String houseCd, String comCd, String ordrNo, String comId, String dsptchNo, String clntId, String emgncyNo, String userId) {
        try {
            return emergencyMapper.deleteEmergency(houseCd, comCd, ordrNo, comId, dsptchNo, clntId, emgncyNo, userId);
        } catch (Exception e) {
            log.error("비상상황 삭제 중 오류 발생", e);
            throw new RuntimeException("비상상황 삭제 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 운송상태 조회
     */
    public List<Map<String, Object>> getTransportStatus(String houseCd, String comCd, String comId, String ordrNo, String dsptchNo) {
        try {
            return emergencyMapper.selectTransportStatus(houseCd, comCd, comId, ordrNo, dsptchNo);
        } catch (Exception e) {
            log.error("운송상태 조회 중 오류 발생", e);
            throw new RuntimeException("운송상태 조회 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 비상상황 등록/수정 시 필수 필드 검증
     */
    private void validateEmergencyParams(Map<String, Object> params) {
        if (params.get("houseCd") == null || params.get("houseCd").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("HOUSE CODE는 필수입니다.");
        }
        if (params.get("comCd") == null || params.get("comCd").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("운영사 CODE는 필수입니다.");
        }
        if (params.get("ordrNo") == null || params.get("ordrNo").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("접수번호는 필수입니다.");
        }
        if (params.get("comId") == null || params.get("comId").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("운송사 ID는 필수입니다.");
        }
        if (params.get("dsptchNo") == null || params.get("dsptchNo").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("배차번호는 필수입니다.");
        }
        if (params.get("clntId") == null || params.get("clntId").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("거래처 ID는 필수입니다.");
        }
        if (params.get("emgncyTpCd") == null || params.get("emgncyTpCd").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("비상상황 코드는 필수입니다.");
        }
        if (params.get("emgncyDesc") == null || params.get("emgncyDesc").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("비상상황 내용은 필수입니다.");
        }
        if (params.get("emergencyStsC") == null || params.get("emergencyStsC").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("비상상황 상태 코드는 필수입니다.");
        }
    }
    
    /**
     * 비상상황 번호 생성
     */
    private String generateEmergencyNumber() {
        String dateStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        // 실제 구현에서는 시퀀스나 카운터를 사용해야 함
        String sequence = String.format("%06d", System.currentTimeMillis() % 1000000);
        return "EMG" + dateStr + sequence;
    }
}
