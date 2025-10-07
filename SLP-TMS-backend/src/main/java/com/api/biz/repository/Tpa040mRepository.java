package com.api.biz.repository;

import com.api.biz.entity.Tpa040m;
import com.api.biz.entity.Tpa040mId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface Tpa040mRepository extends JpaRepository<Tpa040m, Tpa040mId> {
    List<Tpa040m> findByOrderByComNm();



}
