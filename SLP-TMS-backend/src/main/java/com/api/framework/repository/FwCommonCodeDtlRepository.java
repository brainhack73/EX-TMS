package com.api.framework.repository;

import com.api.framework.entity.FwCommonCodeDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FwCommonCodeDtlRepository extends JpaRepository<FwCommonCodeDtl, Long> {
    List<FwCommonCodeDtl> findByCodeGrpAndDelYnAndHouseCdAndComCdOrderByOrderSeq(String codeGrp, String delyn, String houseCd, String comCd);
    List<FwCommonCodeDtl>findByCodeGrp(String codeGrp);
    // 기본 CRUD 메소드는 JpaRepository에서 제공됩니다
    // findAll()
    // findById()
    // save()
    // deleteById()
    // 등...
}
