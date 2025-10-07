package com.api.framework.repository;

import com.api.framework.entity.FwBoardComment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface FwBoardCommentRepository extends JpaRepository<FwBoardComment, Long> {

    List<FwBoardComment> findByBoardIdAndBoardDtIdOrderByFrstRgstDttmDesc(Long boardId , Long boardDtId);
}
