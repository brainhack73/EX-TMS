package com.api.framework.service;

import com.api.framework.entity.FwBoardMgt;
import com.api.framework.repository.FwBoardMgtRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class BoardMgtService {

    private final FwBoardMgtRepository repo;


    public List<FwBoardMgt> getList(String houseCd, String comCd){
        return repo.findByDelYnAndHouseCdAndComCdOrderById("N", houseCd, comCd);
    }

    public FwBoardMgt save(FwBoardMgt boardMgt) {
        if(boardMgt.getId() == null){
            return repo.save(boardMgt);
        }else{
            boardMgt.setLstChgDttm(Instant.now());
            return repo.save(boardMgt);
        }
    }


    @Transactional
    public void delete(FwBoardMgt boardMgt) {
        Optional<FwBoardMgt> item = repo.findById(boardMgt.getId());
        if(item.isPresent()) {
            item.get().setDelYn("Y");
            repo.save(item.get());  // 변경 사항을 저장
        }
    }
}