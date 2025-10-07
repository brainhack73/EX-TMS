package com.api.framework.repository;

import com.api.framework.entity.FwSysPolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface FwSysPolicyRepository extends JpaRepository<FwSysPolicy, Long> {

}
