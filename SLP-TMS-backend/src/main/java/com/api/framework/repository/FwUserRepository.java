package com.api.framework.repository;

import com.api.framework.entity.FwUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface FwUserRepository extends JpaRepository<FwUser, Long> {

    FwUser findByUserId(String userId);
    FwUser findByReToken(String reToken);
    boolean existsByToken(String token);
    List<FwUser> findAllByIsWelder(String isWelder);
    boolean existsByUserId(String userId);

}
