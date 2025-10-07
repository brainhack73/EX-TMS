package com.api.biz.repository;

import com.api.biz.entity.Tpa010m;
import com.api.biz.entity.Tpa050m;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface Tpa010mRepository extends JpaRepository<Tpa010m, String> {

    Optional<Tpa010m> findByHouseCd(@Param("houseCd") String houseCd);


}
