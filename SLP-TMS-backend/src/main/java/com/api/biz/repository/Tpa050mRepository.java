package com.api.biz.repository;

import com.api.biz.entity.Tpa050m;
import com.api.biz.entity.Tpa050mId;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface Tpa050mRepository extends JpaRepository<Tpa050m, Tpa050mId> {
    boolean existsById(Tpa050mId id);

    @Query("SELECT t FROM Tpa050m t WHERE t.id.usrId = :usrId and t.id.houseCd = :houseCd")
    Optional<Tpa050m> findByUsrId(@Param("usrId") String usrId, @Param("houseCd") String houseCd);
    List<Tpa050m> findByUsrNmAndUsrHhpNo(String usrNm, String usrHhpNo);
}
