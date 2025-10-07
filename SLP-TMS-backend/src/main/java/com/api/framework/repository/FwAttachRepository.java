package com.api.framework.repository;

import com.api.framework.entity.FwAttach;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FwAttachRepository extends JpaRepository<FwAttach, String> {
    FwAttach findByFileKey(String atchFileId);
    List<FwAttach> findByGroupKey(String groupKeys);

    // 기본 CRUD 메소드는 JpaRepository에서 제공됩니다
    // findAll()
    // findById()
    // save()
    // deleteById()
    // 등...
}
