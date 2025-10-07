package com.api.framework.repository;

import com.api.framework.entity.FwBoardDt;
import com.api.framework.entity.FwBoardLikeHis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface FwBoardLikeHisRepository extends JpaRepository<FwBoardLikeHis, Long> {

}
