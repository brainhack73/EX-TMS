package com.api.framework.repository;

import com.api.framework.entity.FwUserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface FwUserRoleRepository extends JpaRepository<FwUserRole, Long> {
    List<FwUserRole> findByUserUidAndHouseCd(Long userId, String houseCd);
    boolean existsByUserUidAndRoleId(Long uid, Long roleId);
    Optional<FwUserRole> findByUid(Long uid);
    void deleteByUserUidAndRoleId(Long uid, Long roleId);
}
