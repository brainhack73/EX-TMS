package com.api.framework.repository;

import com.api.framework.entity.FwCommonCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FwCommonCodeRepository extends JpaRepository<FwCommonCode, Long> {
    List<FwCommonCode> findByDelYn(String delyn);
    // 기본 CRUD 메소드는 JpaRepository에서 제공됩니다
    // findAll()
    // findById()
    // save()
    // deleteById()
    // 등...
}
