package com.api.framework.controller;

import com.api.dto.Message;
import com.api.dto.StatusEnum;
import com.api.framework.dto.BoardMgtListRequestDto;
import com.api.framework.dto.BoardMgtSaveRequestDto;
import com.api.framework.dto.BoardMgtDeleteRequestDto;
import com.api.framework.entity.FwBoardMgt;
import com.api.framework.service.BoardMgtService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/board/mgt")
public class BoardMgtController {

    @Autowired
    BoardMgtService service;

    Logger logger = LoggerFactory.getLogger(BoardMgtController.class);

    @PostMapping("/list")
    public ResponseEntity<Object> list(@Valid @RequestBody BoardMgtListRequestDto param) {
        Message message = new Message();
        List<FwBoardMgt> list = service.getList(param.getHouseCd(), param.getComCd());
        message.setStatus(StatusEnum.OK);
        message.setData(list);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<Object> save(@Valid @RequestBody BoardMgtSaveRequestDto param) {
        Message message = new Message();
        FwBoardMgt boardMgt = new FwBoardMgt();
        boardMgt.setId(param.getId());
        boardMgt.setHouseCd(param.getHouseCd());
        boardMgt.setComCd(param.getComCd());
        boardMgt.setBoardName(param.getBoardName());
        boardMgt.setBoardType(param.getBoardType());
        boardMgt.setDescription(param.getDescription());
        boardMgt.setUseYn(param.getUseYn());
        boardMgt.setNoticeYn(param.getNoticeYn());
        boardMgt.setCommentYn(param.getCommentYn());
        boardMgt.setAttachYn(param.getAttachYn());
        FwBoardMgt insert = service.save(boardMgt);
        if(insert != null) {
            message.setStatus(StatusEnum.OK);
            List<FwBoardMgt> list = service.getList(param.getHouseCd(), param.getComCd());
            message.setData(list);
        }else {
            message.setStatus(StatusEnum.INTERNAL_SERVER_ERROR);
        }

        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

    @PostMapping("/delete")
    public ResponseEntity<Object> delete(@Valid @RequestBody BoardMgtDeleteRequestDto param) {
        Message message = new Message();
        FwBoardMgt boardMgt = new FwBoardMgt();
        boardMgt.setId(param.getId());
        service.delete(boardMgt);
        message.setStatus(StatusEnum.OK);
        return new ResponseEntity<>(message, new HttpHeaders(), HttpStatus.OK);
    }

}
