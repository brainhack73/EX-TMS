package com.api.framework.repository;

import com.api.framework.entity.FwRoleGroup;
import com.api.framework.entity.FwUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface FwRoleGroupRepository extends JpaRepository<FwRoleGroup, Long> {
    Optional<FwRoleGroup> findByIdAndHouseCd(Long id, String houseCd);
    List<FwRoleGroup> findByHouseCd(String houseCd);
}
