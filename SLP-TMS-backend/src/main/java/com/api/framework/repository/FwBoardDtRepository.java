package com.api.framework.repository;

import com.api.framework.entity.FwBoardDt;
import com.api.framework.entity.FwBoardMgt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface FwBoardDtRepository extends JpaRepository<FwBoardDt, Long> {

}
