package com.api.framework.repository;

import com.api.framework.entity.FwProgramInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface FwProgramInfoRepository extends JpaRepository<FwProgramInfo, String> {
    List<FwProgramInfo> findAllByOrderByPrgCdDesc();
    List<FwProgramInfo> findByHouseCdOrderByPrgCdDesc(String houseCd);

}
