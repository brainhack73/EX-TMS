package com.api.framework.repository;

import com.api.framework.entity.FwMenuRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface FwMenuRoleRepository extends JpaRepository<FwMenuRole, Long> {
    List<FwMenuRole> findByHouseCdAndRoleId(String houseCd,  int roleId);
    FwMenuRole findByRoleIdAndMenuCodeAndHouseCd(int roleId, String menuCode, String houseCd);
    boolean existsByMenuCodeAndRoleId(String menuCode, int roleId);
}
