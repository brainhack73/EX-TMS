package com.api.framework.repository;

import com.api.framework.entity.FwMenu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FwMenuRepository extends JpaRepository<FwMenu, Long> {

    boolean existsByCode(String code);


}
