package com.api.framework.repository;

import com.api.framework.entity.FwBoardMgt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface FwBoardMgtRepository extends JpaRepository<FwBoardMgt, Long> {
    List<FwBoardMgt> findByDelYnAndHouseCdAndComCdOrderById(String delYn, String houseCd, String comCd);
}
