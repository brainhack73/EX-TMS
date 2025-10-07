package com.api.biz.tms.service;

import com.api.biz.tms.mapper.ClientMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class ClientService {
    
    private final ClientMapper clientMapper;
    
    /**
     * 거래처 목록 조회
     */
    public Map<String, Object> getClientList(Map<String, Object> params) {
        try {
            // 페이징 처리
            int page = Integer.parseInt(params.getOrDefault("page", "1").toString());
            int size = Integer.parseInt(params.getOrDefault("size", "10").toString());
            int offset = (page - 1) * size;
            
            // 목록 조회
            List<Map<String, Object>> list = clientMapper.selectClients(
                (String) params.get("houseCd"),
                (String) params.get("comCd"),
                (String) params.get("comId"),
                (String) params.get("clntNm"),
                (String) params.get("clntTpCd"),
                (String) params.get("clntStsCd"),
                size,
                offset
            );
            
            // 총 개수 조회
            int totalCount = clientMapper.countClients(
                (String) params.get("houseCd"),
                (String) params.get("comCd"),
                (String) params.get("comId"),
                (String) params.get("clntNm")
            );
            
            Map<String, Object> result = new HashMap<>();
            result.put("list", list);
            result.put("totalCount", totalCount);
            result.put("page", page);
            result.put("size", size);
            result.put("totalPages", (int) Math.ceil((double) totalCount / size));
            
            return result;
            
        } catch (Exception e) {
            log.error("거래처 목록 조회 중 오류 발생", e);
            throw new RuntimeException("거래처 목록 조회 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 거래처 상세 조회
     */
    public Map<String, Object> getClient(String houseCd, String comCd, String comId, String clntId) {
        try {
            return clientMapper.selectClient(houseCd, comCd, comId, clntId);
        } catch (Exception e) {
            log.error("거래처 상세 조회 중 오류 발생", e);
            throw new RuntimeException("거래처 상세 조회 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 거래처 등록
     */
    @Transactional
    public int createClient(Map<String, Object> params) {
        try {
            // 필수 필드 검증
            validateClientParams(params);
            
            // 등록자 정보 설정
            params.put("frstUsrId", params.get("userId"));
            
            return clientMapper.insertClient(params);
            
        } catch (Exception e) {
            log.error("거래처 등록 중 오류 발생", e);
            throw new RuntimeException("거래처 등록 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 거래처 수정
     */
    @Transactional
    public int updateClient(Map<String, Object> params) {
        try {
            // 필수 필드 검증
            validateClientParams(params);
            
            // 수정자 정보 설정
            params.put("lstChgUsrId", params.get("userId"));
            
            return clientMapper.updateClient(params);
            
        } catch (Exception e) {
            log.error("거래처 수정 중 오류 발생", e);
            throw new RuntimeException("거래처 수정 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 거래처 삭제
     */
    @Transactional
    public int deleteClient(String houseCd, String comCd, String comId, String clntId, String userId) {
        try {
            return clientMapper.deleteClient(houseCd, comCd, comId, clntId, userId);
        } catch (Exception e) {
            log.error("거래처 삭제 중 오류 발생", e);
            throw new RuntimeException("거래처 삭제 중 오류가 발생했습니다.", e);
        }
    }
    
    /**
     * 거래처 등록/수정 시 필수 필드 검증
     */
    private void validateClientParams(Map<String, Object> params) {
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
        if (params.get("clntNm") == null || params.get("clntNm").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("거래처명은 필수입니다.");
        }
    }
}
